// default package

import android.media.MediaCodec;
import android.os.Build;
import android.os.Bundle;
import android.os.Process;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class br9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lr9 b;

    public /* synthetic */ br9(lr9 lr9Var, byte b) {
        this.a = b;
        this.b = lr9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        lr9 lr9Var;
        long j;
        int dequeueInputBuffer;
        boolean z = false;
        switch (this.a) {
            case 0:
                MediaCodec mediaCodec = this.b.o;
                if (mediaCodec != null) {
                    try {
                        Bundle bundle = new Bundle();
                        bundle.putInt("request-sync", 0);
                        mediaCodec.setParameters(bundle);
                        return;
                    } catch (IllegalStateException unused) {
                        return;
                    }
                }
                return;
            case 1:
                lr9Var = this.b;
                lr9Var.getClass();
                MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
                boolean z2 = false;
                while (!z2) {
                    try {
                        try {
                        } finally {
                        }
                    } catch (RuntimeException e) {
                        if (lr9Var.w) {
                            lr9Var.g.a("video drain failed while stopping", e);
                        } else {
                            lr9Var.q(e);
                        }
                    }
                    if (lr9Var.x) {
                        return;
                    }
                    int dequeueOutputBuffer = lr9Var.o.dequeueOutputBuffer(bufferInfo, 10000L);
                    if (dequeueOutputBuffer == -2) {
                        lr9Var.u(lr9Var.o.getOutputFormat(), true);
                    } else if (dequeueOutputBuffer >= 0) {
                        if (bufferInfo.size > 0 && (bufferInfo.flags & 2) == 0) {
                            if (bufferInfo.presentationTimeUs < lr9Var.C) {
                                lr9Var.J++;
                                lr9Var.H += bufferInfo.size;
                                lr9Var.o(true, bufferInfo);
                                lr9Var.n(bufferInfo.presentationTimeUs);
                                lr9Var.x(true, lr9Var.o.getOutputBuffer(dequeueOutputBuffer), bufferInfo);
                            } else {
                                lr9Var.c0++;
                            }
                        }
                        z2 = (bufferInfo.flags & 4) != 0;
                        lr9Var.o.releaseOutputBuffer(dequeueOutputBuffer, false);
                    }
                }
                return;
            default:
                lr9Var = this.b;
                lr9Var.getClass();
                Process.setThreadPriority(-16);
                MediaCodec.BufferInfo bufferInfo2 = new MediaCodec.BufferInfo();
                long j2 = Long.MIN_VALUE;
                boolean z3 = false;
                long j3 = Long.MIN_VALUE;
                long j4 = 0;
                while (!z) {
                    try {
                        try {
                            if (!lr9Var.x) {
                                z = lr9Var.d(bufferInfo2, z3 ? 10000L : 0L);
                                if (!z) {
                                    if (!z3 && (dequeueInputBuffer = lr9Var.p.dequeueInputBuffer(10000L)) >= 0) {
                                        if (lr9Var.w) {
                                            lr9Var.p.queueInputBuffer(dequeueInputBuffer, 0, 0, j3 == j2 ? 0L : j3 + ((1000000 * j4) / 48000), 4);
                                            z3 = true;
                                        } else {
                                            ByteBuffer inputBuffer = lr9Var.p.getInputBuffer(dequeueInputBuffer);
                                            if (inputBuffer == null) {
                                                lr9Var.p.queueInputBuffer(dequeueInputBuffer, 0, 0, 0L, 0);
                                            } else {
                                                inputBuffer.clear();
                                                j = j2;
                                                int read = lr9Var.q.read(inputBuffer, Math.min(inputBuffer.remaining(), 2048));
                                                if (read <= 0) {
                                                    if (read < 0) {
                                                        int i = lr9Var.Y + 1;
                                                        lr9Var.Y = i;
                                                        if (read == -6 || i >= 3) {
                                                            throw new IllegalStateException("AudioRecord read failed: " + read);
                                                        }
                                                    } else {
                                                        lr9Var.Z++;
                                                    }
                                                    lr9Var.p.queueInputBuffer(dequeueInputBuffer, 0, 0, j3 == j ? 0L : j3 + ((1000000 * j4) / 48000), 0);
                                                } else {
                                                    int i2 = read / 2;
                                                    if (j3 == j) {
                                                        long t = lr9Var.t(i2);
                                                        mr9 mr9Var = lr9Var.g;
                                                        StringBuilder sb = new StringBuilder();
                                                        sb.append("first audio input: basePtsUs=");
                                                        sb.append(t);
                                                        sb.append(", frames=");
                                                        sb.append(i2);
                                                        sb.append(", timestampSource=");
                                                        sb.append(Build.VERSION.SDK_INT >= 24 ? "AudioTimestamp" : "read completion");
                                                        mr9Var.b(sb.toString());
                                                        j3 = t;
                                                    }
                                                    lr9Var.p.queueInputBuffer(dequeueInputBuffer, 0, i2 << 1, j3 + ((1000000 * j4) / 48000), 0);
                                                    j4 += i2;
                                                    lr9Var.i();
                                                }
                                                j2 = j;
                                            }
                                        }
                                    }
                                    j = j2;
                                    j2 = j;
                                }
                            }
                        } catch (RuntimeException e2) {
                            if (lr9Var.w) {
                                lr9Var.g.a("audio capture failed while stopping", e2);
                            } else {
                                lr9Var.q(e2);
                            }
                        }
                        return;
                    } finally {
                    }
                }
                return;
        }
    }
}
