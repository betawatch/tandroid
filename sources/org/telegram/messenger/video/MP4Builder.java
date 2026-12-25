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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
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

    public void createCtts(Track track, daa daaVar) {
        int[] sampleCompositions = track.getSampleCompositions();
        if (sampleCompositions == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        cw2 cw2Var = null;
        for (int i : sampleCompositions) {
            if (cw2Var == null || cw2Var.b != i) {
                cw2Var = new cw2(1, i);
                arrayList.add(cw2Var);
            } else {
                cw2Var.a++;
            }
        }
        dw2 dw2Var = new dw2("ctts");
        dw2Var.e = Collections.EMPTY_LIST;
        bs1.q(hg4.c(dw2.f, dw2Var, dw2Var, arrayList));
        dw2Var.e = arrayList;
        daaVar.a(dw2Var);
    }

    public am4 createFileTypeBox(boolean z) {
        LinkedList linkedList = new LinkedList();
        linkedList.add("isom");
        linkedList.add("iso2");
        linkedList.add(z ? "hvc1" : "avc1");
        linkedList.add("mp41");
        am4 am4Var = new am4("ftyp");
        List list = Collections.EMPTY_LIST;
        am4Var.a = "isom";
        am4Var.b = 512L;
        am4Var.c = linkedList;
        return am4Var;
    }

    public MP4Builder createMovie(Mp4Movie mp4Movie, boolean z, boolean z2) {
        this.currentMp4Movie = mp4Movie;
        FileOutputStream fileOutputStream = new FileOutputStream(mp4Movie.getCacheFile());
        this.fos = fileOutputStream;
        this.fc = fileOutputStream.getChannel();
        am4 createFileTypeBox = createFileTypeBox(z2);
        createFileTypeBox.getBox(this.fc);
        long size = createFileTypeBox.getSize() + this.dataOffset;
        this.dataOffset = size;
        this.wroteSinceLastMdat += size;
        this.splitMdat = z;
        this.mdat = new InterleaveChunkMdat(0);
        this.sizeBuffer = ByteBuffer.allocateDirect(4);
        return this;
    }

    public tu7 createMovieBox(Mp4Movie mp4Movie) {
        tu7 tu7Var = new tu7("moov");
        uu7 uu7Var = new uu7("mvhd");
        uu7Var.r = 1.0d;
        uu7Var.s = 1.0f;
        zy6 zy6Var = zy6.j;
        uu7Var.w = zy6Var;
        Date date = new Date();
        bs1.q(hg4.c(uu7.U, uu7Var, uu7Var, date));
        uu7Var.e = date;
        long j = 4294967296L;
        if (d5f.a(date) >= 4294967296L) {
            uu7Var.h();
        }
        Date date2 = new Date();
        bs1.q(hg4.c(uu7.V, uu7Var, uu7Var, date2));
        uu7Var.f = date2;
        if (d5f.a(date2) >= 4294967296L) {
            uu7Var.h();
        }
        bs1.q(hg4.c(uu7.Y, uu7Var, uu7Var, zy6Var));
        uu7Var.w = zy6Var;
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
        bs1.q(hg4.c(uu7.X, uu7Var, uu7Var, new Long(j2)));
        uu7Var.n = j2;
        if (j2 >= j4) {
            uu7Var.h();
        }
        bs1.q(hg4.c(uu7.W, uu7Var, uu7Var, new Long(timescale)));
        uu7Var.h = timescale;
        long size2 = mp4Movie.getTracks().size() + 1;
        bs1.q(hg4.c(uu7.Z, uu7Var, uu7Var, new Long(size2)));
        uu7Var.x = size2;
        tu7Var.a(uu7Var);
        ArrayList<Track> tracks2 = mp4Movie.getTracks();
        int size3 = tracks2.size();
        while (i < size3) {
            Track track3 = tracks2.get(i);
            i++;
            tu7Var.a(createTrackBox(track3, mp4Movie));
        }
        return tu7Var;
    }

    public m11 createStbl(Track track) {
        daa daaVar = new daa("stbl");
        createStsd(track, daaVar);
        createStts(track, daaVar);
        createCtts(track, daaVar);
        createStss(track, daaVar);
        createStsc(track, daaVar);
        createStsz(track, daaVar);
        createStco(track, daaVar);
        return daaVar;
    }

    public void createStco(Track track, daa daaVar) {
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
        ejb ejbVar = new ejb("stco");
        ejbVar.f = new long[0];
        bs1.q(hg4.c(ejb.n, ejbVar, ejbVar, jArr));
        ejbVar.f = jArr;
        daaVar.a(ejbVar);
    }

    public void createStsc(Track track, daa daaVar) {
        faa faaVar = new faa("stsc");
        faaVar.e = Collections.EMPTY_LIST;
        LinkedList linkedList = new LinkedList();
        bs1.q(hg4.c(faa.h, faaVar, faaVar, linkedList));
        faaVar.e = linkedList;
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
                    bs1.q(hg4.b(faa.f, faaVar, faaVar));
                    faaVar.e.add(new eaa(i2, i3, 1L));
                    i = i3;
                }
                i2++;
                i3 = 0;
            }
        }
        daaVar.a(faaVar);
    }

    public void createStsd(Track track, daa daaVar) {
        daaVar.a(track.getSampleDescriptionBox());
    }

    public void createStss(Track track, daa daaVar) {
        long[] syncSamples = track.getSyncSamples();
        if (syncSamples == null || syncSamples.length <= 0) {
            return;
        }
        szb szbVar = new szb("stss");
        bs1.q(hg4.c(szb.h, szbVar, szbVar, syncSamples));
        szbVar.e = syncSamples;
        daaVar.a(szbVar);
    }

    public void createStsz(Track track, daa daaVar) {
        baa baaVar = new baa("stsz");
        baaVar.f = new long[0];
        long[] jArr = this.track2SampleSizes.get(track);
        bs1.q(hg4.c(baa.s, baaVar, baaVar, jArr));
        baaVar.f = jArr;
        daaVar.a(baaVar);
    }

    public void createStts(Track track, daa daaVar) {
        ArrayList arrayList = new ArrayList();
        dbc dbcVar = null;
        for (long j : track.getSampleDurations()) {
            if (dbcVar == null || dbcVar.b != j) {
                dbcVar = new dbc(1L, j);
                arrayList.add(dbcVar);
            } else {
                dbcVar.a++;
            }
        }
        ebc ebcVar = new ebc("stts");
        ebcVar.e = Collections.EMPTY_LIST;
        bs1.q(hg4.c(ebc.f, ebcVar, ebcVar, arrayList));
        ebcVar.e = arrayList;
        daaVar.a(ebcVar);
    }

    public elc createTrackBox(Track track, Mp4Movie mp4Movie) {
        elc elcVar = new elc("trak");
        jlc jlcVar = new jlc("tkhd");
        zy6 zy6Var = zy6.j;
        jlcVar.x = zy6Var;
        qqa c = hg4.c(jlc.d0, jlcVar, jlcVar, new Boolean(true));
        ss9.a().getClass();
        ss9.b(c);
        jlcVar.g(jlcVar.d() | 1);
        qqa c2 = hg4.c(jlc.e0, jlcVar, jlcVar, new Boolean(true));
        ss9.a().getClass();
        ss9.b(c2);
        jlcVar.g(jlcVar.d() | 2);
        qqa c3 = hg4.c(jlc.f0, jlcVar, jlcVar, new Boolean(true));
        ss9.a().getClass();
        ss9.b(c3);
        jlcVar.g(jlcVar.d() | 4);
        if (track.isAudio()) {
            bs1.q(hg4.c(jlc.a0, jlcVar, jlcVar, zy6Var));
            jlcVar.x = zy6Var;
        } else {
            zy6 matrix = mp4Movie.getMatrix();
            bs1.q(hg4.c(jlc.a0, jlcVar, jlcVar, matrix));
            jlcVar.x = matrix;
        }
        bs1.q(hg4.c(jlc.Y, jlcVar, jlcVar, new Integer(0)));
        jlcVar.s = 0;
        Date creationTime = track.getCreationTime();
        bs1.q(hg4.c(jlc.T, jlcVar, jlcVar, creationTime));
        jlcVar.e = creationTime;
        if (d5f.a(creationTime) >= 4294967296L) {
            jlcVar.h();
        }
        long timescale = (getTimescale(mp4Movie) * track.getDuration()) / track.getTimeScale();
        bs1.q(hg4.c(jlc.W, jlcVar, jlcVar, new Long(timescale)));
        jlcVar.n = timescale;
        if (timescale >= 4294967296L) {
            jlcVar.g(1);
        }
        double height = track.getHeight();
        bs1.q(hg4.c(jlc.c0, jlcVar, jlcVar, new Double(height)));
        jlcVar.H = height;
        double width = track.getWidth();
        bs1.q(hg4.c(jlc.b0, jlcVar, jlcVar, new Double(width)));
        jlcVar.y = width;
        bs1.q(hg4.c(jlc.X, jlcVar, jlcVar, new Integer(0)));
        jlcVar.r = 0;
        Date date = new Date();
        bs1.q(hg4.c(jlc.U, jlcVar, jlcVar, date));
        jlcVar.f = date;
        if (d5f.a(date) >= 4294967296L) {
            jlcVar.h();
        }
        long trackId = track.getTrackId() + 1;
        bs1.q(hg4.c(jlc.V, jlcVar, jlcVar, new Long(trackId)));
        jlcVar.h = trackId;
        float volume = track.getVolume();
        bs1.q(hg4.c(jlc.Z, jlcVar, jlcVar, new Float(volume)));
        jlcVar.w = volume;
        elcVar.a(jlcVar);
        yb3 yb3Var = new yb3("mdia", (byte) 2);
        elcVar.a(yb3Var);
        o57 o57Var = new o57("mdhd");
        o57Var.e = new Date();
        o57Var.f = new Date();
        o57Var.r = "eng";
        Date creationTime2 = track.getCreationTime();
        bs1.q(hg4.c(o57.I, o57Var, o57Var, creationTime2));
        o57Var.e = creationTime2;
        long duration = track.getDuration();
        bs1.q(hg4.c(o57.K, o57Var, o57Var, new Long(duration)));
        o57Var.n = duration;
        long timeScale = track.getTimeScale();
        bs1.q(hg4.c(o57.J, o57Var, o57Var, new Long(timeScale)));
        o57Var.h = timeScale;
        bs1.q(hg4.c(o57.L, o57Var, o57Var, "eng"));
        o57Var.r = "eng";
        yb3Var.a(o57Var);
        qq5 qq5Var = new qq5("hdlr");
        qq5Var.f = null;
        qq5Var.s = true;
        String str = track.isAudio() ? "SoundHandle" : "VideoHandle";
        bs1.q(hg4.c(qq5.y, qq5Var, qq5Var, str));
        qq5Var.f = str;
        String handler = track.getHandler();
        bs1.q(hg4.c(qq5.H, qq5Var, qq5Var, handler));
        qq5Var.e = handler;
        yb3Var.a(qq5Var);
        yb3 yb3Var2 = new yb3("minf", (byte) 3);
        yb3Var2.a(track.getMediaHeaderBox());
        yb3 yb3Var3 = new yb3("dinf", (byte) 0);
        yb3 yb3Var4 = new yb3("dref", (byte) 1);
        yb3Var3.a(yb3Var4);
        xb3 xb3Var = new xb3("url ");
        xb3Var.g(1);
        yb3Var4.a(xb3Var);
        yb3Var2.a(yb3Var3);
        yb3Var2.a(createStbl(track));
        yb3Var.a(yb3Var2);
        return elcVar;
    }

    public void finishMovie(File file) {
        if (file == null) {
            finishMovie();
            return;
        }
        long position = this.fc.position();
        cn.E(this.currentMp4Movie.getCacheFile(), file);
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

    /* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
    private static class InterleaveChunkMdat implements m11 {
        private long contentSize;
        private long dataOffset;
        private m03 parent;

        private InterleaveChunkMdat() {
            this.contentSize = 1073741824L;
            this.dataOffset = 0L;
        }

        private boolean isSmallBox(long j) {
            return j + 8 < 4294967296L;
        }

        @Override // m11
        public void getBox(WritableByteChannel writableByteChannel) {
            ByteBuffer allocate = ByteBuffer.allocate(16);
            long size = getSize();
            if (isSmallBox(size)) {
                allocate.putInt((int) size);
            } else {
                allocate.putInt(1);
            }
            allocate.put(m66.e("mdat"));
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

        @Override // m11
        public m03 getParent() {
            return this.parent;
        }

        @Override // m11
        public long getSize() {
            return this.contentSize + 16;
        }

        @Override // m11
        public String getType() {
            return "mdat";
        }

        public void setContentSize(long j) {
            this.contentSize = j;
        }

        public void setDataOffset(long j) {
            this.dataOffset = j;
        }

        @Override // m11
        public void setParent(m03 m03Var) {
            this.parent = m03Var;
        }

        public /* synthetic */ InterleaveChunkMdat(int i) {
            this();
        }

        public void parse(jc3 jc3Var, ByteBuffer byteBuffer, long j, u11 u11Var) {
        }
    }

    public void createSidx(Track track, daa daaVar) {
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
