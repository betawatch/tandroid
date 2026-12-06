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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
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

    public void createCtts(Track track, d0a d0aVar) {
        int[] sampleCompositions = track.getSampleCompositions();
        if (sampleCompositions == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ft2 ft2Var = null;
        for (int i : sampleCompositions) {
            if (ft2Var == null || ft2Var.b != i) {
                ft2Var = new ft2(1, i);
                arrayList.add(ft2Var);
            } else {
                ft2Var.a++;
            }
        }
        gt2 gt2Var = new gt2("ctts");
        gt2Var.e = Collections.EMPTY_LIST;
        iq1.s(ya4.c(gt2.f, gt2Var, gt2Var, arrayList));
        gt2Var.e = arrayList;
        d0aVar.a(gt2Var);
    }

    public pg4 createFileTypeBox(boolean z) {
        LinkedList linkedList = new LinkedList();
        linkedList.add("isom");
        linkedList.add("iso2");
        linkedList.add(z ? "hvc1" : "avc1");
        linkedList.add("mp41");
        pg4 pg4Var = new pg4("ftyp");
        List list = Collections.EMPTY_LIST;
        pg4Var.a = "isom";
        pg4Var.b = 512L;
        pg4Var.c = linkedList;
        return pg4Var;
    }

    public MP4Builder createMovie(Mp4Movie mp4Movie, boolean z, boolean z2) {
        this.currentMp4Movie = mp4Movie;
        FileOutputStream fileOutputStream = new FileOutputStream(mp4Movie.getCacheFile());
        this.fos = fileOutputStream;
        this.fc = fileOutputStream.getChannel();
        pg4 createFileTypeBox = createFileTypeBox(z2);
        createFileTypeBox.getBox(this.fc);
        long size = createFileTypeBox.getSize() + this.dataOffset;
        this.dataOffset = size;
        this.wroteSinceLastMdat += size;
        this.splitMdat = z;
        this.mdat = new InterleaveChunkMdat(0);
        this.sizeBuffer = ByteBuffer.allocateDirect(4);
        return this;
    }

    public im7 createMovieBox(Mp4Movie mp4Movie) {
        im7 im7Var = new im7("moov");
        jm7 jm7Var = new jm7("mvhd");
        jm7Var.r = 1.0d;
        jm7Var.s = 1.0f;
        eq6 eq6Var = eq6.j;
        jm7Var.w = eq6Var;
        Date date = new Date();
        iq1.s(ya4.c(jm7.R, jm7Var, jm7Var, date));
        jm7Var.e = date;
        long j = 4294967296L;
        if (kqe.a(date) >= 4294967296L) {
            jm7Var.h();
        }
        Date date2 = new Date();
        iq1.s(ya4.c(jm7.S, jm7Var, jm7Var, date2));
        jm7Var.f = date2;
        if (kqe.a(date2) >= 4294967296L) {
            jm7Var.h();
        }
        iq1.s(ya4.c(jm7.V, jm7Var, jm7Var, eq6Var));
        jm7Var.w = eq6Var;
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
        iq1.s(ya4.c(jm7.U, jm7Var, jm7Var, new Long(j2)));
        jm7Var.n = j2;
        if (j2 >= j4) {
            jm7Var.h();
        }
        iq1.s(ya4.c(jm7.T, jm7Var, jm7Var, new Long(timescale)));
        jm7Var.h = timescale;
        long size2 = mp4Movie.getTracks().size() + 1;
        iq1.s(ya4.c(jm7.W, jm7Var, jm7Var, new Long(size2)));
        jm7Var.x = size2;
        im7Var.a(jm7Var);
        ArrayList<Track> tracks2 = mp4Movie.getTracks();
        int size3 = tracks2.size();
        while (i < size3) {
            Track track3 = tracks2.get(i);
            i++;
            im7Var.a(createTrackBox(track3, mp4Movie));
        }
        return im7Var;
    }

    public uz0 createStbl(Track track) {
        d0a d0aVar = new d0a("stbl");
        createStsd(track, d0aVar);
        createStts(track, d0aVar);
        createCtts(track, d0aVar);
        createStss(track, d0aVar);
        createStsc(track, d0aVar);
        createStsz(track, d0aVar);
        createStco(track, d0aVar);
        return d0aVar;
    }

    public void createStco(Track track, d0a d0aVar) {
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
        c8b c8bVar = new c8b("stco");
        c8bVar.f = new long[0];
        iq1.s(ya4.c(c8b.n, c8bVar, c8bVar, jArr));
        c8bVar.f = jArr;
        d0aVar.a(c8bVar);
    }

    public void createStsc(Track track, d0a d0aVar) {
        f0a f0aVar = new f0a("stsc");
        f0aVar.e = Collections.EMPTY_LIST;
        LinkedList linkedList = new LinkedList();
        iq1.s(ya4.c(f0a.h, f0aVar, f0aVar, linkedList));
        f0aVar.e = linkedList;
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
                    iq1.s(ya4.b(f0a.f, f0aVar, f0aVar));
                    f0aVar.e.add(new e0a(i2, i3, 1L));
                    i = i3;
                }
                i2++;
                i3 = 0;
            }
        }
        d0aVar.a(f0aVar);
    }

    public void createStsd(Track track, d0a d0aVar) {
        d0aVar.a(track.getSampleDescriptionBox());
    }

    public void createStss(Track track, d0a d0aVar) {
        long[] syncSamples = track.getSyncSamples();
        if (syncSamples == null || syncSamples.length <= 0) {
            return;
        }
        gob gobVar = new gob("stss");
        iq1.s(ya4.c(gob.h, gobVar, gobVar, syncSamples));
        gobVar.e = syncSamples;
        d0aVar.a(gobVar);
    }

    public void createStsz(Track track, d0a d0aVar) {
        b0a b0aVar = new b0a("stsz");
        b0aVar.f = new long[0];
        long[] jArr = this.track2SampleSizes.get(track);
        iq1.s(ya4.c(b0a.s, b0aVar, b0aVar, jArr));
        b0aVar.f = jArr;
        d0aVar.a(b0aVar);
    }

    public void createStts(Track track, d0a d0aVar) {
        ArrayList arrayList = new ArrayList();
        nzb nzbVar = null;
        for (long j : track.getSampleDurations()) {
            if (nzbVar == null || nzbVar.b != j) {
                nzbVar = new nzb(1L, j);
                arrayList.add(nzbVar);
            } else {
                nzbVar.a++;
            }
        }
        ozb ozbVar = new ozb("stts");
        ozbVar.e = Collections.EMPTY_LIST;
        iq1.s(ya4.c(ozb.f, ozbVar, ozbVar, arrayList));
        ozbVar.e = arrayList;
        d0aVar.a(ozbVar);
    }

    public i9c createTrackBox(Track track, Mp4Movie mp4Movie) {
        i9c i9cVar = new i9c("trak");
        n9c n9cVar = new n9c("tkhd");
        eq6 eq6Var = eq6.j;
        n9cVar.x = eq6Var;
        z6d c = ya4.c(n9c.a0, n9cVar, n9cVar, new Boolean(true));
        bj9.a().getClass();
        bj9.b(c);
        n9cVar.g(n9cVar.d() | 1);
        z6d c2 = ya4.c(n9c.b0, n9cVar, n9cVar, new Boolean(true));
        bj9.a().getClass();
        bj9.b(c2);
        n9cVar.g(n9cVar.d() | 2);
        z6d c3 = ya4.c(n9c.c0, n9cVar, n9cVar, new Boolean(true));
        bj9.a().getClass();
        bj9.b(c3);
        n9cVar.g(n9cVar.d() | 4);
        if (track.isAudio()) {
            iq1.s(ya4.c(n9c.X, n9cVar, n9cVar, eq6Var));
            n9cVar.x = eq6Var;
        } else {
            eq6 matrix = mp4Movie.getMatrix();
            iq1.s(ya4.c(n9c.X, n9cVar, n9cVar, matrix));
            n9cVar.x = matrix;
        }
        iq1.s(ya4.c(n9c.V, n9cVar, n9cVar, new Integer(0)));
        n9cVar.s = 0;
        Date creationTime = track.getCreationTime();
        iq1.s(ya4.c(n9c.Q, n9cVar, n9cVar, creationTime));
        n9cVar.e = creationTime;
        if (kqe.a(creationTime) >= 4294967296L) {
            n9cVar.h();
        }
        long timescale = (getTimescale(mp4Movie) * track.getDuration()) / track.getTimeScale();
        iq1.s(ya4.c(n9c.T, n9cVar, n9cVar, new Long(timescale)));
        n9cVar.n = timescale;
        if (timescale >= 4294967296L) {
            n9cVar.g(1);
        }
        double height = track.getHeight();
        iq1.s(ya4.c(n9c.Z, n9cVar, n9cVar, new Double(height)));
        n9cVar.E = height;
        double width = track.getWidth();
        iq1.s(ya4.c(n9c.Y, n9cVar, n9cVar, new Double(width)));
        n9cVar.y = width;
        iq1.s(ya4.c(n9c.U, n9cVar, n9cVar, new Integer(0)));
        n9cVar.r = 0;
        Date date = new Date();
        iq1.s(ya4.c(n9c.R, n9cVar, n9cVar, date));
        n9cVar.f = date;
        if (kqe.a(date) >= 4294967296L) {
            n9cVar.h();
        }
        long trackId = track.getTrackId() + 1;
        iq1.s(ya4.c(n9c.S, n9cVar, n9cVar, new Long(trackId)));
        n9cVar.h = trackId;
        float volume = track.getVolume();
        iq1.s(ya4.c(n9c.W, n9cVar, n9cVar, new Float(volume)));
        n9cVar.w = volume;
        i9cVar.a(n9cVar);
        z83 z83Var = new z83("mdia", (byte) 2);
        i9cVar.a(z83Var);
        ex6 ex6Var = new ex6("mdhd");
        ex6Var.e = new Date();
        ex6Var.f = new Date();
        ex6Var.r = "eng";
        Date creationTime2 = track.getCreationTime();
        iq1.s(ya4.c(ex6.F, ex6Var, ex6Var, creationTime2));
        ex6Var.e = creationTime2;
        long duration = track.getDuration();
        iq1.s(ya4.c(ex6.H, ex6Var, ex6Var, new Long(duration)));
        ex6Var.n = duration;
        long timeScale = track.getTimeScale();
        iq1.s(ya4.c(ex6.G, ex6Var, ex6Var, new Long(timeScale)));
        ex6Var.h = timeScale;
        iq1.s(ya4.c(ex6.I, ex6Var, ex6Var, "eng"));
        ex6Var.r = "eng";
        z83Var.a(ex6Var);
        si5 si5Var = new si5("hdlr");
        si5Var.f = null;
        si5Var.s = true;
        String str = track.isAudio() ? "SoundHandle" : "VideoHandle";
        iq1.s(ya4.c(si5.y, si5Var, si5Var, str));
        si5Var.f = str;
        String handler = track.getHandler();
        iq1.s(ya4.c(si5.E, si5Var, si5Var, handler));
        si5Var.e = handler;
        z83Var.a(si5Var);
        z83 z83Var2 = new z83("minf", (byte) 3);
        z83Var2.a(track.getMediaHeaderBox());
        z83 z83Var3 = new z83("dinf", (byte) 0);
        z83 z83Var4 = new z83("dref", (byte) 1);
        z83Var3.a(z83Var4);
        y83 y83Var = new y83("url ");
        y83Var.g(1);
        z83Var4.a(y83Var);
        z83Var2.a(z83Var3);
        z83Var2.a(createStbl(track));
        z83Var.a(z83Var2);
        return i9cVar;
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
        ul.E(this.currentMp4Movie.getCacheFile(), file);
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

    /* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
    private static class InterleaveChunkMdat implements uz0 {
        private long contentSize;
        private long dataOffset;
        private sx2 parent;

        private InterleaveChunkMdat() {
            this.contentSize = 1073741824L;
            this.dataOffset = 0L;
        }

        private boolean isSmallBox(long j) {
            return j + 8 < 4294967296L;
        }

        @Override // uz0
        public void getBox(WritableByteChannel writableByteChannel) {
            ByteBuffer allocate = ByteBuffer.allocate(16);
            long size = getSize();
            if (isSmallBox(size)) {
                allocate.putInt((int) size);
            } else {
                allocate.putInt(1);
            }
            allocate.put(ay5.d("mdat"));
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

        @Override // uz0
        public sx2 getParent() {
            return this.parent;
        }

        @Override // uz0
        public long getSize() {
            return this.contentSize + 16;
        }

        @Override // uz0
        public String getType() {
            return "mdat";
        }

        public void setContentSize(long j) {
            this.contentSize = j;
        }

        public void setDataOffset(long j) {
            this.dataOffset = j;
        }

        @Override // uz0
        public void setParent(sx2 sx2Var) {
            this.parent = sx2Var;
        }

        public /* synthetic */ InterleaveChunkMdat(int i) {
            this();
        }

        public void parse(k93 k93Var, ByteBuffer byteBuffer, long j, c01 c01Var) {
        }
    }

    public void createSidx(Track track, d0a d0aVar) {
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
