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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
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
        this.fos.flush();
        if (this.allowSyncFiles) {
            this.fos.getFD().sync();
        }
    }

    public static long gcd(long j, long j2) {
        return j2 == 0 ? j : gcd(j2, j % j2);
    }

    public int addTrack(MediaFormat mediaFormat, boolean z) {
        return this.currentMp4Movie.addTrack(mediaFormat, z);
    }

    public void createCtts(Track track, p0a p0aVar) {
        int[] sampleCompositions = track.getSampleCompositions();
        if (sampleCompositions == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        jt2 jt2Var = null;
        for (int i : sampleCompositions) {
            if (jt2Var == null || jt2Var.b != i) {
                jt2Var = new jt2(1, i);
                arrayList.add(jt2Var);
            } else {
                jt2Var.a++;
            }
        }
        kt2 kt2Var = new kt2("ctts");
        kt2Var.e = Collections.EMPTY_LIST;
        kq1.s(bb4.c(kt2.f, kt2Var, kt2Var, arrayList));
        kt2Var.e = arrayList;
        p0aVar.a(kt2Var);
    }

    public sg4 createFileTypeBox(boolean z) {
        LinkedList linkedList = new LinkedList();
        linkedList.add("isom");
        linkedList.add("iso2");
        linkedList.add(z ? "hvc1" : "avc1");
        linkedList.add("mp41");
        sg4 sg4Var = new sg4("ftyp");
        List list = Collections.EMPTY_LIST;
        sg4Var.a = "isom";
        sg4Var.b = 512L;
        sg4Var.c = linkedList;
        return sg4Var;
    }

    public MP4Builder createMovie(Mp4Movie mp4Movie, boolean z, boolean z2) {
        this.currentMp4Movie = mp4Movie;
        FileOutputStream fileOutputStream = new FileOutputStream(mp4Movie.getCacheFile());
        this.fos = fileOutputStream;
        this.fc = fileOutputStream.getChannel();
        sg4 createFileTypeBox = createFileTypeBox(z2);
        createFileTypeBox.getBox(this.fc);
        long size = createFileTypeBox.getSize() + this.dataOffset;
        this.dataOffset = size;
        this.wroteSinceLastMdat += size;
        this.splitMdat = z;
        this.mdat = new InterleaveChunkMdat(0);
        this.sizeBuffer = ByteBuffer.allocateDirect(4);
        return this;
    }

    public bn7 createMovieBox(Mp4Movie mp4Movie) {
        bn7 bn7Var = new bn7("moov");
        cn7 cn7Var = new cn7("mvhd");
        cn7Var.r = 1.0d;
        cn7Var.s = 1.0f;
        kr6 kr6Var = kr6.j;
        cn7Var.w = kr6Var;
        Date date = new Date();
        kq1.s(bb4.c(cn7.R, cn7Var, cn7Var, date));
        cn7Var.e = date;
        long j = 4294967296L;
        if (vqe.a(date) >= 4294967296L) {
            cn7Var.h();
        }
        Date date2 = new Date();
        kq1.s(bb4.c(cn7.S, cn7Var, cn7Var, date2));
        cn7Var.f = date2;
        if (vqe.a(date2) >= 4294967296L) {
            cn7Var.h();
        }
        kq1.s(bb4.c(cn7.V, cn7Var, cn7Var, kr6Var));
        cn7Var.w = kr6Var;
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
        kq1.s(bb4.c(cn7.U, cn7Var, cn7Var, new Long(j2)));
        cn7Var.n = j2;
        if (j2 >= j4) {
            cn7Var.h();
        }
        kq1.s(bb4.c(cn7.T, cn7Var, cn7Var, new Long(timescale)));
        cn7Var.h = timescale;
        long size2 = mp4Movie.getTracks().size() + 1;
        kq1.s(bb4.c(cn7.W, cn7Var, cn7Var, new Long(size2)));
        cn7Var.x = size2;
        bn7Var.a(cn7Var);
        ArrayList<Track> tracks2 = mp4Movie.getTracks();
        int size3 = tracks2.size();
        while (i < size3) {
            Track track3 = tracks2.get(i);
            i++;
            bn7Var.a(createTrackBox(track3, mp4Movie));
        }
        return bn7Var;
    }

    public zz0 createStbl(Track track) {
        p0a p0aVar = new p0a("stbl");
        createStsd(track, p0aVar);
        createStts(track, p0aVar);
        createCtts(track, p0aVar);
        createStss(track, p0aVar);
        createStsc(track, p0aVar);
        createStsz(track, p0aVar);
        createStco(track, p0aVar);
        return p0aVar;
    }

    public void createStco(Track track, p0a p0aVar) {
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
        t8b t8bVar = new t8b("stco");
        t8bVar.f = new long[0];
        kq1.s(bb4.c(t8b.n, t8bVar, t8bVar, jArr));
        t8bVar.f = jArr;
        p0aVar.a(t8bVar);
    }

    public void createStsc(Track track, p0a p0aVar) {
        r0a r0aVar = new r0a("stsc");
        r0aVar.e = Collections.EMPTY_LIST;
        LinkedList linkedList = new LinkedList();
        kq1.s(bb4.c(r0a.h, r0aVar, r0aVar, linkedList));
        r0aVar.e = linkedList;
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
                    kq1.s(bb4.b(r0a.f, r0aVar, r0aVar));
                    r0aVar.e.add(new q0a(i2, i3, 1L));
                    i = i3;
                }
                i2++;
                i3 = 0;
            }
        }
        p0aVar.a(r0aVar);
    }

    public void createStsd(Track track, p0a p0aVar) {
        p0aVar.a(track.getSampleDescriptionBox());
    }

    public void createStss(Track track, p0a p0aVar) {
        long[] syncSamples = track.getSyncSamples();
        if (syncSamples == null || syncSamples.length <= 0) {
            return;
        }
        yob yobVar = new yob("stss");
        kq1.s(bb4.c(yob.h, yobVar, yobVar, syncSamples));
        yobVar.e = syncSamples;
        p0aVar.a(yobVar);
    }

    public void createStsz(Track track, p0a p0aVar) {
        n0a n0aVar = new n0a("stsz");
        n0aVar.f = new long[0];
        long[] jArr = this.track2SampleSizes.get(track);
        kq1.s(bb4.c(n0a.s, n0aVar, n0aVar, jArr));
        n0aVar.f = jArr;
        p0aVar.a(n0aVar);
    }

    public void createStts(Track track, p0a p0aVar) {
        ArrayList arrayList = new ArrayList();
        c0c c0cVar = null;
        for (long j : track.getSampleDurations()) {
            if (c0cVar == null || c0cVar.b != j) {
                c0cVar = new c0c(1L, j);
                arrayList.add(c0cVar);
            } else {
                c0cVar.a++;
            }
        }
        d0c d0cVar = new d0c("stts");
        d0cVar.e = Collections.EMPTY_LIST;
        kq1.s(bb4.c(d0c.f, d0cVar, d0cVar, arrayList));
        d0cVar.e = arrayList;
        p0aVar.a(d0cVar);
    }

    public w9c createTrackBox(Track track, Mp4Movie mp4Movie) {
        w9c w9cVar = new w9c("trak");
        bac bacVar = new bac("tkhd");
        kr6 kr6Var = kr6.j;
        bacVar.x = kr6Var;
        mga c = bb4.c(bac.a0, bacVar, bacVar, new Boolean(true));
        xj9.a().getClass();
        xj9.b(c);
        bacVar.g(bacVar.d() | 1);
        mga c2 = bb4.c(bac.b0, bacVar, bacVar, new Boolean(true));
        xj9.a().getClass();
        xj9.b(c2);
        bacVar.g(bacVar.d() | 2);
        mga c3 = bb4.c(bac.c0, bacVar, bacVar, new Boolean(true));
        xj9.a().getClass();
        xj9.b(c3);
        bacVar.g(bacVar.d() | 4);
        if (track.isAudio()) {
            kq1.s(bb4.c(bac.X, bacVar, bacVar, kr6Var));
            bacVar.x = kr6Var;
        } else {
            kr6 matrix = mp4Movie.getMatrix();
            kq1.s(bb4.c(bac.X, bacVar, bacVar, matrix));
            bacVar.x = matrix;
        }
        kq1.s(bb4.c(bac.V, bacVar, bacVar, new Integer(0)));
        bacVar.s = 0;
        Date creationTime = track.getCreationTime();
        kq1.s(bb4.c(bac.Q, bacVar, bacVar, creationTime));
        bacVar.e = creationTime;
        if (vqe.a(creationTime) >= 4294967296L) {
            bacVar.h();
        }
        long timescale = (getTimescale(mp4Movie) * track.getDuration()) / track.getTimeScale();
        kq1.s(bb4.c(bac.T, bacVar, bacVar, new Long(timescale)));
        bacVar.n = timescale;
        if (timescale >= 4294967296L) {
            bacVar.g(1);
        }
        double height = track.getHeight();
        kq1.s(bb4.c(bac.Z, bacVar, bacVar, new Double(height)));
        bacVar.E = height;
        double width = track.getWidth();
        kq1.s(bb4.c(bac.Y, bacVar, bacVar, new Double(width)));
        bacVar.y = width;
        kq1.s(bb4.c(bac.U, bacVar, bacVar, new Integer(0)));
        bacVar.r = 0;
        Date date = new Date();
        kq1.s(bb4.c(bac.R, bacVar, bacVar, date));
        bacVar.f = date;
        if (vqe.a(date) >= 4294967296L) {
            bacVar.h();
        }
        long trackId = track.getTrackId() + 1;
        kq1.s(bb4.c(bac.S, bacVar, bacVar, new Long(trackId)));
        bacVar.h = trackId;
        float volume = track.getVolume();
        kq1.s(bb4.c(bac.W, bacVar, bacVar, new Float(volume)));
        bacVar.w = volume;
        w9cVar.a(bacVar);
        c93 c93Var = new c93("mdia", (byte) 2);
        w9cVar.a(c93Var);
        xx6 xx6Var = new xx6("mdhd");
        xx6Var.e = new Date();
        xx6Var.f = new Date();
        xx6Var.r = "eng";
        Date creationTime2 = track.getCreationTime();
        kq1.s(bb4.c(xx6.F, xx6Var, xx6Var, creationTime2));
        xx6Var.e = creationTime2;
        long duration = track.getDuration();
        kq1.s(bb4.c(xx6.H, xx6Var, xx6Var, new Long(duration)));
        xx6Var.n = duration;
        long timeScale = track.getTimeScale();
        kq1.s(bb4.c(xx6.G, xx6Var, xx6Var, new Long(timeScale)));
        xx6Var.h = timeScale;
        kq1.s(bb4.c(xx6.I, xx6Var, xx6Var, "eng"));
        xx6Var.r = "eng";
        c93Var.a(xx6Var);
        vj5 vj5Var = new vj5("hdlr");
        vj5Var.f = null;
        vj5Var.s = true;
        String str = track.isAudio() ? "SoundHandle" : "VideoHandle";
        kq1.s(bb4.c(vj5.y, vj5Var, vj5Var, str));
        vj5Var.f = str;
        String handler = track.getHandler();
        kq1.s(bb4.c(vj5.E, vj5Var, vj5Var, handler));
        vj5Var.e = handler;
        c93Var.a(vj5Var);
        c93 c93Var2 = new c93("minf", (byte) 3);
        c93Var2.a(track.getMediaHeaderBox());
        c93 c93Var3 = new c93("dinf", (byte) 0);
        c93 c93Var4 = new c93("dref", (byte) 1);
        c93Var3.a(c93Var4);
        b93 b93Var = new b93("url ");
        b93Var.g(1);
        c93Var4.a(b93Var);
        c93Var2.a(c93Var3);
        c93Var2.a(createStbl(track));
        c93Var.a(c93Var2);
        return w9cVar;
    }

    public void finishMovie(File file) {
        if (file == null) {
            finishMovie();
            return;
        }
        this.fos.flush();
        long position = this.fc.position();
        if (this.allowSyncFiles) {
            this.fos.getFD().sync();
        }
        am.E(this.currentMp4Movie.getCacheFile(), file);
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
        if (!z2) {
            return 0L;
        }
        this.fos.flush();
        if (this.allowSyncFiles) {
            this.fos.getFD().sync();
        }
        return this.fc.position();
    }

    /* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
    private static class InterleaveChunkMdat implements zz0 {
        private long contentSize;
        private long dataOffset;
        private ux2 parent;

        private InterleaveChunkMdat() {
            this.contentSize = 1073741824L;
            this.dataOffset = 0L;
        }

        private boolean isSmallBox(long j) {
            return j + 8 < 4294967296L;
        }

        @Override // zz0
        public void getBox(WritableByteChannel writableByteChannel) {
            ByteBuffer allocate = ByteBuffer.allocate(16);
            long size = getSize();
            if (isSmallBox(size)) {
                allocate.putInt((int) size);
            } else {
                allocate.putInt(1);
            }
            allocate.put(dz5.d("mdat"));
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

        @Override // zz0
        public ux2 getParent() {
            return this.parent;
        }

        @Override // zz0
        public long getSize() {
            return this.contentSize + 16;
        }

        @Override // zz0
        public String getType() {
            return "mdat";
        }

        public void setContentSize(long j) {
            this.contentSize = j;
        }

        public void setDataOffset(long j) {
            this.dataOffset = j;
        }

        @Override // zz0
        public void setParent(ux2 ux2Var) {
            this.parent = ux2Var;
        }

        public /* synthetic */ InterleaveChunkMdat(int i) {
            this();
        }

        public void parse(n93 n93Var, ByteBuffer byteBuffer, long j, h01 h01Var) {
        }
    }

    public void createSidx(Track track, p0a p0aVar) {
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
        this.fos.flush();
        if (this.allowSyncFiles) {
            this.fos.getFD().sync();
        }
        this.fc.close();
        this.fos.close();
    }
}
