// default package

import android.media.MediaCodec;
import android.os.Build;
import android.os.Bundle;
import android.os.Process;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class gv9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qv9 b;

    public /* synthetic */ gv9(qv9 qv9Var, byte b) {
        this.a = b;
        this.b = qv9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        qv9 qv9Var;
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
                qv9Var = this.b;
                qv9Var.getClass();
                MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
                boolean z2 = false;
                while (!z2) {
                    try {
                        try {
                        } finally {
                        }
                    } catch (RuntimeException e) {
                        if (qv9Var.w) {
                            qv9Var.g.a("video drain failed while stopping", e);
                        } else {
                            qv9Var.q(e);
                        }
                    }
                    if (qv9Var.x) {
                        return;
                    }
                    int dequeueOutputBuffer = qv9Var.o.dequeueOutputBuffer(bufferInfo, 10000L);
                    if (dequeueOutputBuffer == -2) {
                        qv9Var.u(qv9Var.o.getOutputFormat(), true);
                    } else if (dequeueOutputBuffer >= 0) {
                        if (bufferInfo.size > 0 && (bufferInfo.flags & 2) == 0) {
                            if (bufferInfo.presentationTimeUs < qv9Var.C) {
                                qv9Var.J++;
                                qv9Var.H += bufferInfo.size;
                                qv9Var.o(true, bufferInfo);
                                qv9Var.n(bufferInfo.presentationTimeUs);
                                qv9Var.x(true, qv9Var.o.getOutputBuffer(dequeueOutputBuffer), bufferInfo);
                            } else {
                                qv9Var.c0++;
                            }
                        }
                        z2 = (bufferInfo.flags & 4) != 0;
                        qv9Var.o.releaseOutputBuffer(dequeueOutputBuffer, false);
                    }
                }
                return;
            default:
                qv9Var = this.b;
                qv9Var.getClass();
                Process.setThreadPriority(-16);
                MediaCodec.BufferInfo bufferInfo2 = new MediaCodec.BufferInfo();
                long j2 = Long.MIN_VALUE;
                boolean z3 = false;
                long j3 = Long.MIN_VALUE;
                long j4 = 0;
                while (!z) {
                    try {
                        try {
                            if (!qv9Var.x) {
                                z = qv9Var.d(bufferInfo2, z3 ? 10000L : 0L);
                                if (!z) {
                                    if (!z3 && (dequeueInputBuffer = qv9Var.p.dequeueInputBuffer(10000L)) >= 0) {
                                        if (qv9Var.w) {
                                            qv9Var.p.queueInputBuffer(dequeueInputBuffer, 0, 0, j3 == j2 ? 0L : j3 + ((1000000 * j4) / 48000), 4);
                                            z3 = true;
                                        } else {
                                            ByteBuffer inputBuffer = qv9Var.p.getInputBuffer(dequeueInputBuffer);
                                            if (inputBuffer == null) {
                                                qv9Var.p.queueInputBuffer(dequeueInputBuffer, 0, 0, 0L, 0);
                                            } else {
                                                inputBuffer.clear();
                                                j = j2;
                                                int read = qv9Var.q.read(inputBuffer, Math.min(inputBuffer.remaining(), 2048));
                                                if (read <= 0) {
                                                    if (read < 0) {
                                                        int i = qv9Var.Y + 1;
                                                        qv9Var.Y = i;
                                                        if (read == -6 || i >= 3) {
                                                            throw new IllegalStateException("AudioRecord read failed: " + read);
                                                        }
                                                    } else {
                                                        qv9Var.Z++;
                                                    }
                                                    qv9Var.p.queueInputBuffer(dequeueInputBuffer, 0, 0, j3 == j ? 0L : j3 + ((1000000 * j4) / 48000), 0);
                                                } else {
                                                    int i2 = read / 2;
                                                    if (j3 == j) {
                                                        long t = qv9Var.t(i2);
                                                        rv9 rv9Var = qv9Var.g;
                                                        StringBuilder sb = new StringBuilder();
                                                        sb.append("first audio input: basePtsUs=");
                                                        sb.append(t);
                                                        sb.append(", frames=");
                                                        sb.append(i2);
                                                        sb.append(", timestampSource=");
                                                        sb.append(Build.VERSION.SDK_INT >= 24 ? "AudioTimestamp" : "read completion");
                                                        rv9Var.b(sb.toString());
                                                        j3 = t;
                                                    }
                                                    qv9Var.p.queueInputBuffer(dequeueInputBuffer, 0, i2 << 1, j3 + ((1000000 * j4) / 48000), 0);
                                                    j4 += i2;
                                                    qv9Var.i();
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
                            if (qv9Var.w) {
                                qv9Var.g.a("audio capture failed while stopping", e2);
                            } else {
                                qv9Var.q(e2);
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
