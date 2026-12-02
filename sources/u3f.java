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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public abstract class u3f {
    public static mt9 a(File file, xs9 xs9Var, long j, long j2, boolean z, lt9 lt9Var) {
        long j3;
        long j4;
        String str;
        String str2;
        xs9 xs9Var2 = xs9Var;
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
            int i = lt9Var.c;
            synchronized (xs9Var) {
                xs9Var2.t = i;
            }
            if (trackFormat2 != null) {
                xs9Var2.n(trackFormat2, false);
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
                    dt3.e("Trim range has no video sync sample");
                    return null;
                }
                if (j6 == max) {
                    xs9Var2.n(trackFormat, true);
                    b(file, xs9Var2, max, max, max2);
                    str2 = "copy";
                    j4 = 0;
                } else {
                    long min = Math.min(j7, max2);
                    is9 is9Var = new is9((byte) 2);
                    j4 = 0;
                    w3f.c(file, j6, max, min, lt9Var.a, lt9Var.b, lt9Var.c, is9Var);
                    if (((MediaFormat) is9Var.d) == null || ((ArrayList) is9Var.b).isEmpty()) {
                        dt3.e("Re-encoded trim start produced no frames");
                        return null;
                    }
                    boolean m = xs9.m(trackFormat, (MediaFormat) is9Var.d, "csd-0", "csd-1");
                    if (min >= max2) {
                        xs9Var2.n(m ? trackFormat : (MediaFormat) is9Var.d, true);
                        e(xs9Var2, is9Var, max);
                        str2 = "reencode-range-in-gop";
                        max = max;
                    } else {
                        if (m) {
                            xs9Var2.n(trackFormat, true);
                            e(xs9Var2, is9Var, max);
                            b(file, xs9Var2, j7, max, max2);
                            max = max;
                            str = "reencode-head";
                        } else {
                            max = max;
                            w3f.c(file, j6, max, max2, lt9Var.a, lt9Var.b, lt9Var.c, new bi2(xs9Var2, max, (byte) 6));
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
                            xs9Var2.q(false, allocateDirect, bufferInfo, -max);
                            mediaExtractor.advance();
                            xs9Var2 = xs9Var;
                        }
                    } finally {
                    }
                }
                return new mt9(max / 1000, xs9Var.h(), str2);
            } finally {
            }
        } finally {
        }
    }

    public static void b(File file, xs9 xs9Var, long j, long j2, long j3) {
        ByteBuffer byteBuffer;
        MediaCodec.BufferInfo bufferInfo;
        xs9 xs9Var2;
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
                    xs9Var2 = xs9Var;
                    xs9Var2.q(true, byteBuffer, bufferInfo, -j2);
                } else {
                    byteBuffer = allocateDirect;
                    bufferInfo = bufferInfo2;
                    xs9Var2 = xs9Var;
                }
                mediaExtractor.advance();
                xs9Var = xs9Var2;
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

    public static void e(xs9 xs9Var, is9 is9Var, long j) {
        ArrayList arrayList = (ArrayList) is9Var.b;
        for (int i = 0; i < arrayList.size(); i++) {
            xs9Var.q(true, (ByteBuffer) arrayList.get(i), (MediaCodec.BufferInfo) ((ArrayList) is9Var.c).get(i), -j);
        }
    }
}
