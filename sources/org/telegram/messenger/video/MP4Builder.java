package org.telegram.messenger.video;

import android.media.MediaCodec;
import android.media.MediaFormat;
import java.io.File;
import java.io.FileOutputStream;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.WritableByteChannel;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public class MP4Builder {
    private boolean splitMdat;
    private boolean wasFirstVideoFrame;
    private InterleaveChunkMdat mdat = null;
    private Mp4Movie currentMp4Movie = null;
    private FileOutputStream fos = null;
    private FileChannel fc = null;
    private long dataOffset = 0;
    private long wroteSinceLastMdat = 0;
    private boolean writeNewMdat = true;
    private HashMap<Track, long[]> track2SampleSizes = new HashMap<>();
    private ByteBuffer sizeBuffer = null;
    private boolean allowSyncFiles = true;

    private void flushCurrentMdat() {
        long position = this.fc.position();
        this.fc.position(this.mdat.getOffset());
        this.mdat.getBox(this.fc);
        this.fc.position(position);
        this.mdat.setDataOffset(0L);
        this.mdat.setContentSize(0L);
    }

    public static long gcd(long j, long j2) {
        return j2 == 0 ? j : gcd(j2, j % j2);
    }

    public int addTrack(MediaFormat mediaFormat, boolean z) {
        return this.currentMp4Movie.addTrack(mediaFormat, z);
    }

    public void createCtts(Track track, z2a z2aVar) {
        int[] sampleCompositions = track.getSampleCompositions();
        if (sampleCompositions == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        it2 it2Var = null;
        for (int i : sampleCompositions) {
            if (it2Var == null || it2Var.b != i) {
                it2Var = new it2(1, i);
                arrayList.add(it2Var);
            } else {
                it2Var.a++;
            }
        }
        jt2 jt2Var = new jt2("ctts");
        jt2Var.e = Collections.EMPTY_LIST;
        oq1.q(nc4.c(jt2.f, jt2Var, jt2Var, arrayList));
        jt2Var.e = arrayList;
        z2aVar.a(jt2Var);
    }

    public di4 createFileTypeBox(boolean z) {
        LinkedList linkedList = new LinkedList();
        linkedList.add("isom");
        linkedList.add("iso2");
        linkedList.add(z ? "hvc1" : "avc1");
        linkedList.add("mp41");
        di4 di4Var = new di4("ftyp");
        List list = Collections.EMPTY_LIST;
        di4Var.a = "isom";
        di4Var.b = 512L;
        di4Var.c = linkedList;
        return di4Var;
    }

    public MP4Builder createMovie(Mp4Movie mp4Movie, boolean z, boolean z2) {
        this.currentMp4Movie = mp4Movie;
        FileOutputStream fileOutputStream = new FileOutputStream(mp4Movie.getCacheFile());
        this.fos = fileOutputStream;
        this.fc = fileOutputStream.getChannel();
        di4 createFileTypeBox = createFileTypeBox(z2);
        createFileTypeBox.getBox(this.fc);
        long size = createFileTypeBox.getSize() + this.dataOffset;
        this.dataOffset = size;
        this.wroteSinceLastMdat += size;
        this.splitMdat = z;
        this.mdat = new InterleaveChunkMdat(0);
        this.sizeBuffer = ByteBuffer.allocateDirect(4);
        return this;
    }

    public fp7 createMovieBox(Mp4Movie mp4Movie) {
        fp7 fp7Var = new fp7("moov");
        gp7 gp7Var = new gp7("mvhd");
        gp7Var.r = 1.0d;
        gp7Var.s = 1.0f;
        pt6 pt6Var = pt6.j;
        gp7Var.w = pt6Var;
        Date date = new Date();
        oq1.q(nc4.c(gp7.U, gp7Var, gp7Var, date));
        gp7Var.e = date;
        long j = 4294967296L;
        if (fkh.a(date) >= 4294967296L) {
            gp7Var.h();
        }
        Date date2 = new Date();
        oq1.q(nc4.c(gp7.V, gp7Var, gp7Var, date2));
        gp7Var.f = date2;
        if (fkh.a(date2) >= 4294967296L) {
            gp7Var.h();
        }
        oq1.q(nc4.c(gp7.Y, gp7Var, gp7Var, pt6Var));
        gp7Var.w = pt6Var;
        long timescale = getTimescale(mp4Movie);
        ArrayList<Track> tracks = mp4Movie.getTracks();
        int size = tracks.size();
        int i = 0;
        long j2 = 0;
        int i2 = 0;
        while (i2 < size) {
            Track track = tracks.get(i2);
            i2++;
            Track track2 = track;
            track2.prepare();
            long j3 = j;
            long duration = (track2.getDuration() * timescale) / track2.getTimeScale();
            if (duration > j2) {
                j2 = duration;
            }
            j = j3;
        }
        long j4 = j;
        oq1.q(nc4.c(gp7.X, gp7Var, gp7Var, new Long(j2)));
        gp7Var.n = j2;
        if (j2 >= j4) {
            gp7Var.h();
        }
        oq1.q(nc4.c(gp7.W, gp7Var, gp7Var, new Long(timescale)));
        gp7Var.h = timescale;
        long size2 = mp4Movie.getTracks().size() + 1;
        oq1.q(nc4.c(gp7.Z, gp7Var, gp7Var, new Long(size2)));
        gp7Var.x = size2;
        fp7Var.a(gp7Var);
        ArrayList<Track> tracks2 = mp4Movie.getTracks();
        int size3 = tracks2.size();
        while (i < size3) {
            Track track3 = tracks2.get(i);
            i++;
            fp7Var.a(createTrackBox(track3, mp4Movie));
        }
        return fp7Var;
    }

    public g01 createStbl(Track track) {
        z2a z2aVar = new z2a("stbl");
        createStsd(track, z2aVar);
        createStts(track, z2aVar);
        createCtts(track, z2aVar);
        createStss(track, z2aVar);
        createStsc(track, z2aVar);
        createStsz(track, z2aVar);
        createStco(track, z2aVar);
        return z2aVar;
    }

    public void createStco(Track track, z2a z2aVar) {
        ArrayList arrayList = new ArrayList();
        ArrayList<Sample> samples = track.getSamples();
        int size = samples.size();
        long j = -1;
        int i = 0;
        while (i < size) {
            Sample sample = samples.get(i);
            i++;
            Sample sample2 = sample;
            long offset = sample2.getOffset();
            if (j != -1 && j != offset) {
                j = -1;
            }
            if (j == -1) {
                arrayList.add(Long.valueOf(offset));
            }
            j = sample2.getSize() + offset;
        }
        long[] jArr = new long[arrayList.size()];
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            jArr[i2] = ((Long) arrayList.get(i2)).longValue();
        }
        lab labVar = new lab("stco");
        labVar.f = new long[0];
        oq1.q(nc4.c(lab.n, labVar, labVar, jArr));
        labVar.f = jArr;
        z2aVar.a(labVar);
    }

    public void createStsc(Track track, z2a z2aVar) {
        b3a b3aVar = new b3a("stsc");
        b3aVar.e = Collections.EMPTY_LIST;
        LinkedList linkedList = new LinkedList();
        oq1.q(nc4.c(b3a.h, b3aVar, b3aVar, linkedList));
        b3aVar.e = linkedList;
        int size = track.getSamples().size();
        int i = -1;
        int i2 = 1;
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            Sample sample = track.getSamples().get(i4);
            long size2 = sample.getSize() + sample.getOffset();
            i3++;
            if (i4 == size - 1 || size2 != track.getSamples().get(i4 + 1).getOffset()) {
                if (i != i3) {
                    oq1.q(nc4.b(b3a.f, b3aVar, b3aVar));
                    b3aVar.e.add(new a3a(i2, i3, 1L));
                    i = i3;
                }
                i2++;
                i3 = 0;
            }
        }
        z2aVar.a(b3aVar);
    }

    public void createStsd(Track track, z2a z2aVar) {
        z2aVar.a(track.getSampleDescriptionBox());
    }

    public void createStss(Track track, z2a z2aVar) {
        long[] syncSamples = track.getSyncSamples();
        if (syncSamples == null || syncSamples.length <= 0) {
            return;
        }
        crb crbVar = new crb("stss");
        oq1.q(nc4.c(crb.h, crbVar, crbVar, syncSamples));
        crbVar.e = syncSamples;
        z2aVar.a(crbVar);
    }

    public void createStsz(Track track, z2a z2aVar) {
        x2a x2aVar = new x2a("stsz");
        x2aVar.f = new long[0];
        long[] jArr = this.track2SampleSizes.get(track);
        oq1.q(nc4.c(x2a.s, x2aVar, x2aVar, jArr));
        x2aVar.f = jArr;
        z2aVar.a(x2aVar);
    }

    public void createStts(Track track, z2a z2aVar) {
        ArrayList arrayList = new ArrayList();
        vpe vpeVar = null;
        for (long j : track.getSampleDurations()) {
            if (vpeVar == null || vpeVar.b != j) {
                vpeVar = new vpe(1L, j);
                arrayList.add(vpeVar);
            } else {
                vpeVar.a++;
            }
        }
        wpe wpeVar = new wpe("stts");
        wpeVar.e = Collections.EMPTY_LIST;
        oq1.q(nc4.c(wpe.f, wpeVar, wpeVar, arrayList));
        wpeVar.e = arrayList;
        z2aVar.a(wpeVar);
    }

    public xze createTrackBox(Track track, Mp4Movie mp4Movie) {
        xze xzeVar = new xze("trak");
        c0f c0fVar = new c0f("tkhd");
        pt6 pt6Var = pt6.j;
        c0fVar.x = pt6Var;
        zia c = nc4.c(c0f.d0, c0fVar, c0fVar, new Boolean(true));
        zl9.a().getClass();
        zl9.b(c);
        c0fVar.g(c0fVar.d() | 1);
        zia c2 = nc4.c(c0f.e0, c0fVar, c0fVar, new Boolean(true));
        zl9.a().getClass();
        zl9.b(c2);
        c0fVar.g(c0fVar.d() | 2);
        zia c3 = nc4.c(c0f.f0, c0fVar, c0fVar, new Boolean(true));
        zl9.a().getClass();
        zl9.b(c3);
        c0fVar.g(c0fVar.d() | 4);
        if (track.isAudio()) {
            oq1.q(nc4.c(c0f.a0, c0fVar, c0fVar, pt6Var));
            c0fVar.x = pt6Var;
        } else {
            pt6 matrix = mp4Movie.getMatrix();
            oq1.q(nc4.c(c0f.a0, c0fVar, c0fVar, matrix));
            c0fVar.x = matrix;
        }
        oq1.q(nc4.c(c0f.Y, c0fVar, c0fVar, new Integer(0)));
        c0fVar.s = 0;
        Date creationTime = track.getCreationTime();
        oq1.q(nc4.c(c0f.T, c0fVar, c0fVar, creationTime));
        c0fVar.e = creationTime;
        if (fkh.a(creationTime) >= 4294967296L) {
            c0fVar.h();
        }
        long timescale = (getTimescale(mp4Movie) * track.getDuration()) / track.getTimeScale();
        oq1.q(nc4.c(c0f.W, c0fVar, c0fVar, new Long(timescale)));
        c0fVar.n = timescale;
        if (timescale >= 4294967296L) {
            c0fVar.g(1);
        }
        double height = track.getHeight();
        oq1.q(nc4.c(c0f.c0, c0fVar, c0fVar, new Double(height)));
        c0fVar.H = height;
        double width = track.getWidth();
        oq1.q(nc4.c(c0f.b0, c0fVar, c0fVar, new Double(width)));
        c0fVar.y = width;
        oq1.q(nc4.c(c0f.X, c0fVar, c0fVar, new Integer(0)));
        c0fVar.r = 0;
        Date date = new Date();
        oq1.q(nc4.c(c0f.U, c0fVar, c0fVar, date));
        c0fVar.f = date;
        if (fkh.a(date) >= 4294967296L) {
            c0fVar.h();
        }
        long trackId = track.getTrackId() + 1;
        oq1.q(nc4.c(c0f.V, c0fVar, c0fVar, new Long(trackId)));
        c0fVar.h = trackId;
        float volume = track.getVolume();
        oq1.q(nc4.c(c0f.Z, c0fVar, c0fVar, new Float(volume)));
        c0fVar.w = volume;
        xzeVar.a(c0fVar);
        w83 w83Var = new w83("mdia", (byte) 2);
        xzeVar.a(w83Var);
        f07 f07Var = new f07("mdhd");
        f07Var.e = new Date();
        f07Var.f = new Date();
        f07Var.r = "eng";
        Date creationTime2 = track.getCreationTime();
        oq1.q(nc4.c(f07.I, f07Var, f07Var, creationTime2));
        f07Var.e = creationTime2;
        long duration = track.getDuration();
        oq1.q(nc4.c(f07.K, f07Var, f07Var, new Long(duration)));
        f07Var.n = duration;
        long timeScale = track.getTimeScale();
        oq1.q(nc4.c(f07.J, f07Var, f07Var, new Long(timeScale)));
        f07Var.h = timeScale;
        oq1.q(nc4.c(f07.L, f07Var, f07Var, "eng"));
        f07Var.r = "eng";
        w83Var.a(f07Var);
        zk5 zk5Var = new zk5("hdlr");
        zk5Var.f = null;
        zk5Var.s = true;
        String str = track.isAudio() ? "SoundHandle" : "VideoHandle";
        oq1.q(nc4.c(zk5.y, zk5Var, zk5Var, str));
        zk5Var.f = str;
        String handler = track.getHandler();
        oq1.q(nc4.c(zk5.H, zk5Var, zk5Var, handler));
        zk5Var.e = handler;
        w83Var.a(zk5Var);
        w83 w83Var2 = new w83("minf", (byte) 3);
        w83Var2.a(track.getMediaHeaderBox());
        w83 w83Var3 = new w83("dinf", (byte) 0);
        w83 w83Var4 = new w83("dref", (byte) 1);
        w83Var3.a(w83Var4);
        v83 v83Var = new v83("url ");
        v83Var.g(1);
        w83Var4.a(v83Var);
        w83Var2.a(w83Var3);
        w83Var2.a(createStbl(track));
        w83Var.a(w83Var2);
        return xzeVar;
    }

    public void finishMovie(File file) {
        if (file == null) {
            finishMovie();
            return;
        }
        long position = this.fc.position();
        nm.E(this.currentMp4Movie.getCacheFile(), file);
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
        try {
            FileChannel channel = randomAccessFile.getChannel();
            try {
                channel.position(position);
                if (this.mdat.getContentSize() != 0) {
                    channel.position(this.mdat.getOffset());
                    this.mdat.getBox(channel);
                    channel.position(position);
                }
                this.track2SampleSizes.clear();
                ArrayList<Track> tracks = this.currentMp4Movie.getTracks();
                int size = tracks.size();
                int i = 0;
                while (i < size) {
                    Track track = tracks.get(i);
                    i++;
                    Track track2 = track;
                    ArrayList<Sample> samples = track2.getSamples();
                    int size2 = samples.size();
                    long[] jArr = new long[size2];
                    for (int i2 = 0; i2 < size2; i2++) {
                        jArr[i2] = samples.get(i2).getSize();
                    }
                    this.track2SampleSizes.put(track2, jArr);
                }
                createMovieBox(this.currentMp4Movie).getBox(channel);
                channel.close();
                randomAccessFile.close();
            } finally {
            }
        } catch (Throwable th) {
            try {
                randomAccessFile.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public long getLastFrameTimestamp(int i) {
        return this.currentMp4Movie.getLastFrameTimestamp(i);
    }

    public long getTimescale(Mp4Movie mp4Movie) {
        long timeScale = !mp4Movie.getTracks().isEmpty() ? mp4Movie.getTracks().iterator().next().getTimeScale() : 0L;
        ArrayList<Track> tracks = mp4Movie.getTracks();
        int size = tracks.size();
        int i = 0;
        while (i < size) {
            Track track = tracks.get(i);
            i++;
            timeScale = gcd(track.getTimeScale(), timeScale);
        }
        return timeScale;
    }

    public void setAllowSyncFiles(boolean z) {
        this.allowSyncFiles = z;
    }

    public long writeSampleData(int i, ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo, boolean z) {
        boolean z2;
        if (this.writeNewMdat) {
            this.mdat.setContentSize(0L);
            this.mdat.getBox(this.fc);
            this.mdat.setDataOffset(this.dataOffset);
            this.dataOffset += 16;
            this.wroteSinceLastMdat += 16;
            this.writeNewMdat = false;
        }
        InterleaveChunkMdat interleaveChunkMdat = this.mdat;
        interleaveChunkMdat.setContentSize(interleaveChunkMdat.getContentSize() + bufferInfo.size);
        long j = this.wroteSinceLastMdat + bufferInfo.size;
        this.wroteSinceLastMdat = j;
        if (j >= 32768) {
            z2 = true;
            if (this.splitMdat) {
                flushCurrentMdat();
                this.writeNewMdat = true;
            }
            this.wroteSinceLastMdat = 0L;
        } else {
            z2 = false;
        }
        this.currentMp4Movie.addSample(i, this.dataOffset, bufferInfo);
        if (z) {
            this.sizeBuffer.position(0);
            this.sizeBuffer.putInt(bufferInfo.size - 4);
            this.sizeBuffer.position(0);
            this.fc.write(this.sizeBuffer);
            byteBuffer.position(bufferInfo.offset + 4);
        } else {
            byteBuffer.position(bufferInfo.offset);
        }
        byteBuffer.limit(bufferInfo.offset + bufferInfo.size);
        this.fc.write(byteBuffer);
        this.dataOffset += bufferInfo.size;
        if (z2) {
            return this.fc.position();
        }
        return 0L;
    }

    /* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
    private static class InterleaveChunkMdat implements g01 {
        private long contentSize;
        private long dataOffset;
        private ox2 parent;

        private InterleaveChunkMdat() {
            this.contentSize = 1073741824L;
            this.dataOffset = 0L;
        }

        private boolean isSmallBox(long j) {
            return j + 8 < 4294967296L;
        }

        @Override // g01
        public void getBox(WritableByteChannel writableByteChannel) {
            ByteBuffer allocate = ByteBuffer.allocate(16);
            long size = getSize();
            if (isSmallBox(size)) {
                allocate.putInt((int) size);
            } else {
                allocate.putInt(1);
            }
            allocate.put(q06.e("mdat"));
            if (isSmallBox(size)) {
                allocate.put(new byte[8]);
            } else {
                allocate.putLong(size);
            }
            allocate.rewind();
            writableByteChannel.write(allocate);
        }

        public long getContentSize() {
            return this.contentSize;
        }

        public long getOffset() {
            return this.dataOffset;
        }

        @Override // g01
        public ox2 getParent() {
            return this.parent;
        }

        @Override // g01
        public long getSize() {
            return this.contentSize + 16;
        }

        @Override // g01
        public String getType() {
            return "mdat";
        }

        public void setContentSize(long j) {
            this.contentSize = j;
        }

        public void setDataOffset(long j) {
            this.dataOffset = j;
        }

        @Override // g01
        public void setParent(ox2 ox2Var) {
            this.parent = ox2Var;
        }

        public /* synthetic */ InterleaveChunkMdat(int i) {
            this();
        }

        public void parse(h93 h93Var, ByteBuffer byteBuffer, long j, p01 p01Var) {
        }
    }

    public void createSidx(Track track, z2a z2aVar) {
    }

    public void finishMovie() {
        if (this.mdat.getContentSize() != 0) {
            flushCurrentMdat();
        }
        ArrayList<Track> tracks = this.currentMp4Movie.getTracks();
        int size = tracks.size();
        int i = 0;
        while (i < size) {
            Track track = tracks.get(i);
            i++;
            Track track2 = track;
            ArrayList<Sample> samples = track2.getSamples();
            int size2 = samples.size();
            long[] jArr = new long[size2];
            for (int i2 = 0; i2 < size2; i2++) {
                jArr[i2] = samples.get(i2).getSize();
            }
            this.track2SampleSizes.put(track2, jArr);
        }
        createMovieBox(this.currentMp4Movie).getBox(this.fc);
        if (this.allowSyncFiles) {
            this.fos.getFD().sync();
        }
        this.fc.close();
        this.fos.close();
    }
}
