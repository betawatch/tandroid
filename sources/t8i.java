// default package

import android.media.MediaCodec;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class t8i {
    public static r93 a(File file, vn9 vn9Var, long j, long j2, boolean z, io9 io9Var) {
        long j3;
        long j4;
        String str;
        String str2;
        vn9 vn9Var2 = vn9Var;
        long max = Math.max(0L, j * 1000);
        long max2 = Math.max(max, j2 * 1000);
        MediaExtractor mediaExtractor = new MediaExtractor();
        try {
            mediaExtractor.setDataSource(file.getAbsolutePath());
            int d = d(mediaExtractor, true);
            int d2 = d(mediaExtractor, false);
            if (d < 0 || (z && d2 < 0)) {
                throw new IOException("Source file has no required tracks");
            }
            MediaFormat trackFormat = mediaExtractor.getTrackFormat(d);
            MediaFormat trackFormat2 = z ? mediaExtractor.getTrackFormat(d2) : null;
            mediaExtractor.release();
            byte b = io9Var.d;
            synchronized (vn9Var) {
                vn9Var2.u = b;
            }
            if (trackFormat2 != null) {
                vn9Var2.o(trackFormat2, false);
            }
            mediaExtractor = new MediaExtractor();
            try {
                mediaExtractor.setDataSource(file.getAbsolutePath());
                int d3 = d(mediaExtractor, true);
                long j5 = Long.MAX_VALUE;
                if (d3 >= 0) {
                    mediaExtractor.selectTrack(d3);
                    j3 = Long.MIN_VALUE;
                    while (true) {
                        if (mediaExtractor.getSampleTime() < 0) {
                            break;
                        }
                        long sampleTime = mediaExtractor.getSampleTime();
                        boolean z2 = (mediaExtractor.getSampleFlags() & 1) != 0;
                        if (sampleTime >= max2) {
                            break;
                        }
                        if (z2) {
                            if (sampleTime > max) {
                                j5 = sampleTime;
                                break;
                            }
                            j3 = sampleTime;
                        }
                        mediaExtractor.advance();
                    }
                } else {
                    j3 = Long.MIN_VALUE;
                }
                mediaExtractor.release();
                long[] jArr = {j3, j5};
                long j6 = jArr[0];
                long j7 = jArr[1];
                if (j6 == Long.MIN_VALUE) {
                    ld6.o("Trim range has no video sync sample");
                    return null;
                }
                if (j6 == max) {
                    vn9Var2.o(trackFormat, true);
                    b(file, vn9Var2, max, max, max2);
                    str2 = "copy";
                    j4 = 0;
                } else {
                    long min = Math.min(j7, max2);
                    lu6 lu6Var = new lu6((byte) 17);
                    j4 = 0;
                    u8i.c(file, j6, max, min, io9Var.a, io9Var.b, io9Var.c, io9Var.d, lu6Var);
                    if (((MediaFormat) lu6Var.d) == null || ((ArrayList) lu6Var.b).isEmpty()) {
                        ld6.o("Re-encoded trim start produced no frames");
                        return null;
                    }
                    boolean n = vn9.n(trackFormat, (MediaFormat) lu6Var.d, "csd-0", "csd-1");
                    if (min >= max2) {
                        vn9Var2.o(n ? trackFormat : (MediaFormat) lu6Var.d, true);
                        e(vn9Var2, lu6Var, max);
                        str2 = "reencode-range-in-gop";
                        max = max;
                    } else {
                        if (n) {
                            vn9Var2.o(trackFormat, true);
                            e(vn9Var2, lu6Var, max);
                            b(file, vn9Var2, j7, max, max2);
                            max = max;
                            str = "reencode-head";
                        } else {
                            max = max;
                            u8i.c(file, j6, max, max2, io9Var.a, io9Var.b, io9Var.c, io9Var.d, new mg2(vn9Var2, max, (byte) 7));
                            str = "reencode-all";
                        }
                        str2 = str;
                    }
                }
                if (z) {
                    mediaExtractor = new MediaExtractor();
                    MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
                    ByteBuffer allocateDirect = ByteBuffer.allocateDirect(TLObject.FLAG_21);
                    try {
                        mediaExtractor.setDataSource(file.getAbsolutePath());
                        int d4 = d(mediaExtractor, false);
                        if (d4 < 0) {
                            throw new IOException("Source track disappeared");
                        }
                        mediaExtractor.selectTrack(d4);
                        mediaExtractor.seekTo(max, 2);
                        while (mediaExtractor.getSampleTime() >= j4 && mediaExtractor.getSampleTime() < max) {
                            mediaExtractor.advance();
                        }
                        while (mediaExtractor.getSampleTime() >= j4 && mediaExtractor.getSampleTime() < max2) {
                            allocateDirect.clear();
                            int readSampleData = mediaExtractor.readSampleData(allocateDirect, 0);
                            if (readSampleData < 0) {
                                break;
                            }
                            bufferInfo.set(0, readSampleData, mediaExtractor.getSampleTime(), mediaExtractor.getSampleFlags());
                            vn9Var2.r(false, allocateDirect, bufferInfo, -max);
                            mediaExtractor.advance();
                            vn9Var2 = vn9Var;
                        }
                    } finally {
                    }
                }
                return new r93(max / 1000, vn9Var.h(), str2);
            } finally {
            }
        } finally {
        }
    }

    public static void b(File file, vn9 vn9Var, long j, long j2, long j3) {
        ByteBuffer byteBuffer;
        MediaCodec.BufferInfo bufferInfo;
        vn9 vn9Var2;
        MediaExtractor mediaExtractor = new MediaExtractor();
        MediaCodec.BufferInfo bufferInfo2 = new MediaCodec.BufferInfo();
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(TLObject.FLAG_21);
        try {
            mediaExtractor.setDataSource(file.getAbsolutePath());
            int d = d(mediaExtractor, true);
            if (d < 0) {
                throw new IOException("Source track disappeared");
            }
            mediaExtractor.selectTrack(d);
            mediaExtractor.seekTo(j, 0);
            while (mediaExtractor.getSampleTime() >= 0) {
                long sampleTime = mediaExtractor.getSampleTime();
                if (sampleTime >= j3) {
                    break;
                }
                if (sampleTime >= j) {
                    allocateDirect.clear();
                    int readSampleData = mediaExtractor.readSampleData(allocateDirect, 0);
                    if (readSampleData < 0) {
                        break;
                    }
                    bufferInfo2.set(0, readSampleData, sampleTime, mediaExtractor.getSampleFlags());
                    byteBuffer = allocateDirect;
                    bufferInfo = bufferInfo2;
                    vn9Var2 = vn9Var;
                    vn9Var2.r(true, byteBuffer, bufferInfo, -j2);
                } else {
                    byteBuffer = allocateDirect;
                    bufferInfo = bufferInfo2;
                    vn9Var2 = vn9Var;
                }
                mediaExtractor.advance();
                vn9Var = vn9Var2;
                allocateDirect = byteBuffer;
                bufferInfo2 = bufferInfo;
            }
        } finally {
            mediaExtractor.release();
        }
    }

    public static void c(File file) {
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
            try {
                randomAccessFile.setLength(0L);
                randomAccessFile.close();
            } finally {
            }
        } catch (IOException unused) {
        }
        if (file.exists()) {
            file.delete();
        }
    }

    public static int d(MediaExtractor mediaExtractor, boolean z) {
        String str = z ? "video/" : "audio/";
        for (int i = 0; i < mediaExtractor.getTrackCount(); i++) {
            String string = mediaExtractor.getTrackFormat(i).getString("mime");
            if (string != null && string.startsWith(str)) {
                return i;
            }
        }
        return -1;
    }

    public static void e(vn9 vn9Var, lu6 lu6Var, long j) {
        ArrayList arrayList = (ArrayList) lu6Var.b;
        for (int i = 0; i < arrayList.size(); i++) {
            vn9Var.r(true, (ByteBuffer) arrayList.get(i), (MediaCodec.BufferInfo) ((ArrayList) lu6Var.c).get(i), -j);
        }
    }
}
