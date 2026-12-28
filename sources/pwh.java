// default package

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.opengl.EGL14;
import android.opengl.EGLExt;
import android.opengl.GLES20;
import android.os.SystemClock;
import android.view.Surface;
import java.io.File;
import java.io.IOException;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.FloatBuffer;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public abstract class pwh {
    public static int a(MediaExtractor mediaExtractor) {
        for (int i = 0; i < mediaExtractor.getTrackCount(); i++) {
            String string = mediaExtractor.getTrackFormat(i).getString("mime");
            if (string != null && string.startsWith("video/")) {
                return i;
            }
        }
        return -1;
    }

    public static int b(MediaExtractor mediaExtractor, MediaCodec mediaCodec, MediaCodec mediaCodec2, yx9 yx9Var, long j, long j2, zx9 zx9Var) {
        long j3;
        boolean z;
        long j4;
        long j5;
        boolean z2;
        boolean z3;
        int i;
        int dequeueOutputBuffer;
        int dequeueInputBuffer;
        MediaCodec mediaCodec3 = mediaCodec;
        MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
        MediaCodec.BufferInfo bufferInfo2 = new MediaCodec.BufferInfo();
        int i2 = 0;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean z4 = false;
        int i3 = 0;
        boolean z5 = false;
        boolean z6 = false;
        int i4 = 0;
        while (!z4) {
            if (z5 || (dequeueInputBuffer = mediaCodec3.dequeueInputBuffer(10000L)) < 0) {
                j3 = elapsedRealtime;
                z = z4;
                j4 = 10000;
                j5 = 0;
                z2 = false;
            } else {
                long sampleTime = mediaExtractor.getSampleTime();
                int i5 = (mediaExtractor.getSampleFlags() & 1) != 0 ? 1 : i2;
                if (sampleTime < 0 || (sampleTime >= j2 && i5 != 0)) {
                    j3 = elapsedRealtime;
                    z = z4;
                    j5 = 0;
                    j4 = 10000;
                    mediaCodec3 = mediaCodec;
                    mediaCodec3.queueInputBuffer(dequeueInputBuffer, 0, 0, 0L, 4);
                } else {
                    ByteBuffer inputBuffer = mediaCodec3.getInputBuffer(dequeueInputBuffer);
                    int readSampleData = inputBuffer == null ? -1 : mediaExtractor.readSampleData(inputBuffer, i2);
                    if (readSampleData < 0) {
                        j3 = elapsedRealtime;
                        z = z4;
                        j5 = 0;
                        j4 = 10000;
                        mediaCodec3.queueInputBuffer(dequeueInputBuffer, 0, 0, 0L, 4);
                        mediaCodec3 = mediaCodec;
                    } else {
                        j3 = elapsedRealtime;
                        z = z4;
                        j5 = 0;
                        j4 = 10000;
                        mediaCodec3 = mediaCodec;
                        mediaCodec3.queueInputBuffer(dequeueInputBuffer, 0, readSampleData, sampleTime, 0);
                        mediaExtractor.advance();
                        z2 = true;
                    }
                }
                z5 = true;
                z2 = true;
            }
            if (z6 || (dequeueOutputBuffer = mediaCodec3.dequeueOutputBuffer(bufferInfo, j4)) < 0) {
                z3 = true;
            } else {
                long j6 = bufferInfo.presentationTimeUs;
                boolean z7 = bufferInfo.size > 0 && j6 >= j && j6 < j2;
                mediaCodec3.releaseOutputBuffer(dequeueOutputBuffer, z7);
                if (z7) {
                    synchronized (yx9Var.c) {
                        long elapsedRealtime2 = SystemClock.elapsedRealtime() + 2500;
                        while (!yx9Var.n) {
                            long elapsedRealtime3 = elapsedRealtime2 - SystemClock.elapsedRealtime();
                            if (elapsedRealtime3 <= j5) {
                                throw new IOException("Decoded frame did not arrive");
                            }
                            try {
                                yx9Var.c.wait(elapsedRealtime3);
                                j5 = 0;
                            } catch (InterruptedException e) {
                                Thread.currentThread().interrupt();
                                throw new IOException("Video re-encoding was interrupted", e);
                            }
                        }
                        yx9Var.n = false;
                    }
                    yx9Var.l.updateTexImage();
                    yx9Var.l.getTransformMatrix(yx9Var.d);
                    GLES20.glViewport(0, 0, yx9Var.a, yx9Var.b);
                    GLES20.glUseProgram(yx9Var.j);
                    GLES20.glActiveTexture(33984);
                    GLES20.glBindTexture(36197, yx9Var.k);
                    int glGetAttribLocation = GLES20.glGetAttribLocation(yx9Var.j, "aPosition");
                    int glGetAttribLocation2 = GLES20.glGetAttribLocation(yx9Var.j, "aTextureCoord");
                    FloatBuffer floatBuffer = yx9Var.e;
                    floatBuffer.position(0);
                    GLES20.glVertexAttribPointer(glGetAttribLocation, 2, 5126, false, 16, (Buffer) yx9Var.e);
                    GLES20.glEnableVertexAttribArray(glGetAttribLocation);
                    floatBuffer.position(2);
                    GLES20.glVertexAttribPointer(glGetAttribLocation2, 2, 5126, false, 16, (Buffer) yx9Var.e);
                    GLES20.glEnableVertexAttribArray(glGetAttribLocation2);
                    z3 = true;
                    GLES20.glUniformMatrix4fv(GLES20.glGetUniformLocation(yx9Var.j, "uTextureMatrix"), 1, false, yx9Var.d, 0);
                    GLES20.glDrawArrays(5, 0, 4);
                    EGLExt.eglPresentationTimeANDROID(yx9Var.g, yx9Var.i, j6 * 1000);
                    if (!EGL14.eglSwapBuffers(yx9Var.g, yx9Var.i)) {
                        ua5.o(Integer.toHexString(EGL14.eglGetError()), "eglSwapBuffers failed: 0x");
                        return 0;
                    }
                } else {
                    z3 = true;
                }
                if ((bufferInfo.flags & 4) != 0) {
                    mediaCodec2.signalEndOfInputStream();
                    z6 = z3;
                }
                z2 = z3;
            }
            int dequeueOutputBuffer2 = mediaCodec2.dequeueOutputBuffer(bufferInfo2, z6 ? 10000L : 0L);
            int i6 = i4;
            z4 = z;
            while (dequeueOutputBuffer2 != -1) {
                if (dequeueOutputBuffer2 != -2) {
                    if (dequeueOutputBuffer2 >= 0) {
                        ByteBuffer outputBuffer = mediaCodec2.getOutputBuffer(dequeueOutputBuffer2);
                        int i7 = bufferInfo2.flags;
                        boolean z8 = (i7 & 2) != 0 ? z3 : false;
                        if (outputBuffer != null && (i = bufferInfo2.size) > 0 && !z8) {
                            if (i6 > 0 && (i7 & 1) != 0 && i > i6) {
                                bufferInfo2.offset += i6;
                                bufferInfo2.size = i - i6;
                            }
                            zx9Var.u(outputBuffer, bufferInfo2);
                            i3++;
                        }
                        boolean z9 = (bufferInfo2.flags & 4) != 0 ? z3 : false;
                        mediaCodec2.releaseOutputBuffer(dequeueOutputBuffer2, false);
                        z4 = z9;
                        if (z9) {
                            break;
                        }
                    }
                } else {
                    MediaFormat outputFormat = mediaCodec2.getOutputFormat();
                    i6 = qv9.f(outputFormat);
                    zx9Var.y(outputFormat);
                }
                dequeueOutputBuffer2 = mediaCodec2.dequeueOutputBuffer(bufferInfo2, 0L);
                z2 = z3;
            }
            long elapsedRealtime4 = SystemClock.elapsedRealtime();
            if (z2) {
                elapsedRealtime = elapsedRealtime4;
            } else {
                if (elapsedRealtime4 - j3 > 5000) {
                    as3.d("Video re-encoding stalled");
                    return 0;
                }
                elapsedRealtime = j3;
            }
            i4 = i6;
            i2 = 0;
        }
        return i3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00cf A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00c2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void c(File file, long j, long j2, long j3, int i, int i2, int i3, int i4, zx9 zx9Var) {
        Throwable th;
        MediaCodec mediaCodec;
        Surface surface;
        Throwable th2;
        MediaCodec mediaCodec2;
        Surface surface2;
        yx9 yx9Var;
        MediaCodec mediaCodec3;
        yx9 yx9Var2;
        MediaExtractor mediaExtractor = new MediaExtractor();
        MediaCodec mediaCodec4 = null;
        try {
            mediaExtractor.setDataSource(file.getAbsolutePath());
            int a = a(mediaExtractor);
            if (a < 0) {
                throw new IOException("Source file has no video track");
            }
            mediaExtractor.selectTrack(a);
            mediaExtractor.seekTo(j, 0);
            MediaFormat trackFormat = mediaExtractor.getTrackFormat(a);
            mediaCodec = MediaCodec.createEncoderByType("video/avc");
            try {
                mediaCodec.configure(qv9.c(i, i2, i3, i4), (Surface) null, (MediaCrypto) null, 1);
                surface2 = mediaCodec.createInputSurface();
            } catch (IllegalArgumentException e) {
                e = e;
                th2 = e;
                mediaCodec2 = null;
                surface2 = null;
                try {
                    throw new IOException("Video re-encoding failed", th2);
                } catch (Throwable th3) {
                    th = th3;
                    mediaCodec3 = mediaCodec4;
                    mediaCodec4 = mediaCodec2;
                    yx9Var = mediaCodec3;
                    if (mediaCodec4 != null) {
                        try {
                            mediaCodec4.stop();
                        } catch (IllegalStateException unused) {
                        }
                        mediaCodec4.release();
                    }
                    if (yx9Var != 0) {
                        yx9Var.d();
                    }
                    if (mediaCodec != null) {
                        try {
                            mediaCodec.stop();
                        } catch (IllegalStateException unused2) {
                        }
                        mediaCodec.release();
                    }
                    if (surface2 != null) {
                        surface2.release();
                    }
                    mediaExtractor.release();
                    throw th;
                }
            } catch (IllegalStateException e2) {
                e = e2;
                th2 = e;
                mediaCodec2 = null;
                surface2 = null;
                throw new IOException("Video re-encoding failed", th2);
            } catch (Throwable th4) {
                th = th4;
                surface = null;
                surface2 = surface;
                yx9Var = surface;
                if (mediaCodec4 != null) {
                }
                if (yx9Var != 0) {
                }
                if (mediaCodec != null) {
                }
                if (surface2 != null) {
                }
                mediaExtractor.release();
                throw th;
            }
            try {
                mediaCodec.start();
                yx9Var2 = new yx9(surface2, i, i2);
            } catch (IllegalArgumentException e3) {
                e = e3;
                th2 = e;
                mediaCodec2 = null;
                throw new IOException("Video re-encoding failed", th2);
            } catch (IllegalStateException e4) {
                e = e4;
                th2 = e;
                mediaCodec2 = null;
                throw new IOException("Video re-encoding failed", th2);
            } catch (Throwable th5) {
                th = th5;
                yx9Var = 0;
            }
            try {
                MediaCodec createDecoderByType = MediaCodec.createDecoderByType(trackFormat.getString("mime"));
                try {
                    createDecoderByType.configure(trackFormat, yx9Var2.m, (MediaCrypto) null, 0);
                    createDecoderByType.start();
                    mediaCodec2 = createDecoderByType;
                    try {
                        b(mediaExtractor, mediaCodec2, mediaCodec, yx9Var2, j2, j3, zx9Var);
                        try {
                            mediaCodec2.stop();
                        } catch (IllegalStateException unused3) {
                        }
                        mediaCodec2.release();
                        yx9Var2.d();
                        try {
                            mediaCodec.stop();
                        } catch (IllegalStateException unused4) {
                        }
                        mediaCodec.release();
                        if (surface2 != null) {
                            surface2.release();
                        }
                        mediaExtractor.release();
                    } catch (IllegalArgumentException e5) {
                        e = e5;
                        th2 = e;
                        mediaCodec4 = yx9Var2;
                        throw new IOException("Video re-encoding failed", th2);
                    } catch (IllegalStateException e6) {
                        e = e6;
                        th2 = e;
                        mediaCodec4 = yx9Var2;
                        throw new IOException("Video re-encoding failed", th2);
                    } catch (Throwable th6) {
                        th = th6;
                        th = th;
                        mediaCodec3 = yx9Var2;
                        mediaCodec4 = mediaCodec2;
                        yx9Var = mediaCodec3;
                        if (mediaCodec4 != null) {
                        }
                        if (yx9Var != 0) {
                        }
                        if (mediaCodec != null) {
                        }
                        if (surface2 != null) {
                        }
                        mediaExtractor.release();
                        throw th;
                    }
                } catch (IllegalArgumentException e7) {
                    e = e7;
                    mediaCodec2 = createDecoderByType;
                    th2 = e;
                    mediaCodec4 = yx9Var2;
                    throw new IOException("Video re-encoding failed", th2);
                } catch (IllegalStateException e8) {
                    e = e8;
                    mediaCodec2 = createDecoderByType;
                    th2 = e;
                    mediaCodec4 = yx9Var2;
                    throw new IOException("Video re-encoding failed", th2);
                } catch (Throwable th7) {
                    th = th7;
                    mediaCodec2 = createDecoderByType;
                }
            } catch (IllegalArgumentException e9) {
                e = e9;
                th2 = e;
                mediaCodec2 = null;
                mediaCodec4 = yx9Var2;
                throw new IOException("Video re-encoding failed", th2);
            } catch (IllegalStateException e10) {
                e = e10;
                th2 = e;
                mediaCodec2 = null;
                mediaCodec4 = yx9Var2;
                throw new IOException("Video re-encoding failed", th2);
            } catch (Throwable th8) {
                th = th8;
                yx9Var = yx9Var2;
                if (mediaCodec4 != null) {
                }
                if (yx9Var != 0) {
                }
                if (mediaCodec != null) {
                }
                if (surface2 != null) {
                }
                mediaExtractor.release();
                throw th;
            }
        } catch (IllegalArgumentException e11) {
            e = e11;
            th2 = e;
            mediaCodec2 = null;
            mediaCodec = null;
            surface2 = null;
            throw new IOException("Video re-encoding failed", th2);
        } catch (IllegalStateException e12) {
            e = e12;
            th2 = e;
            mediaCodec2 = null;
            mediaCodec = null;
            surface2 = null;
            throw new IOException("Video re-encoding failed", th2);
        } catch (Throwable th9) {
            th = th9;
            mediaCodec = null;
            surface = null;
        }
    }
}
