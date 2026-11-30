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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class u0f {
    public static cr9 a(File file, lq9 lq9Var, long j, long j2, boolean z, br9 br9Var) {
        long j3;
        long j4;
        String str;
        String str2;
        lq9 lq9Var2 = lq9Var;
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
            int i = br9Var.c;
            synchronized (lq9Var) {
                lq9Var2.t = i;
            }
            if (trackFormat2 != null) {
                lq9Var2.n(trackFormat2, false);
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
                    bv3.e("Trim range has no video sync sample");
                    return null;
                }
                if (j6 == max) {
                    lq9Var2.n(trackFormat, true);
                    b(file, lq9Var2, max, max, max2);
                    str2 = "copy";
                    j4 = 0;
                } else {
                    long min = Math.min(j7, max2);
                    uq9 uq9Var = new uq9((byte) 1);
                    j4 = 0;
                    x0f.c(file, j6, max, min, br9Var.a, br9Var.b, br9Var.c, uq9Var);
                    if (((MediaFormat) uq9Var.d) == null || ((ArrayList) uq9Var.b).isEmpty()) {
                        bv3.e("Re-encoded trim start produced no frames");
                        return null;
                    }
                    boolean m = lq9.m(trackFormat, (MediaFormat) uq9Var.d, "csd-0", "csd-1");
                    if (min >= max2) {
                        lq9Var2.n(m ? trackFormat : (MediaFormat) uq9Var.d, true);
                        e(lq9Var2, uq9Var, max);
                        str2 = "reencode-range-in-gop";
                        max = max;
                    } else {
                        if (m) {
                            lq9Var2.n(trackFormat, true);
                            e(lq9Var2, uq9Var, max);
                            b(file, lq9Var2, j7, max, max2);
                            max = max;
                            str = "reencode-head";
                        } else {
                            max = max;
                            x0f.c(file, j6, max, max2, br9Var.a, br9Var.b, br9Var.c, new hh2(lq9Var2, max, (byte) 6));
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
                            lq9Var2.q(false, allocateDirect, bufferInfo, -max);
                            mediaExtractor.advance();
                            lq9Var2 = lq9Var;
                        }
                    } finally {
                    }
                }
                return new cr9(max / 1000, lq9Var.h(), str2);
            } finally {
            }
        } finally {
        }
    }

    public static void b(File file, lq9 lq9Var, long j, long j2, long j3) {
        ByteBuffer byteBuffer;
        MediaCodec.BufferInfo bufferInfo;
        lq9 lq9Var2;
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
                    lq9Var2 = lq9Var;
                    lq9Var2.q(true, byteBuffer, bufferInfo, -j2);
                } else {
                    byteBuffer = allocateDirect;
                    bufferInfo = bufferInfo2;
                    lq9Var2 = lq9Var;
                }
                mediaExtractor.advance();
                lq9Var = lq9Var2;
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

    public static void e(lq9 lq9Var, uq9 uq9Var, long j) {
        ArrayList arrayList = (ArrayList) uq9Var.b;
        for (int i = 0; i < arrayList.size(); i++) {
            lq9Var.q(true, (ByteBuffer) arrayList.get(i), (MediaCodec.BufferInfo) ((ArrayList) uq9Var.c).get(i), -j);
        }
    }
}
