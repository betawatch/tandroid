// default package

import android.media.MediaCodec;
import android.os.Build;
import android.os.Bundle;
import android.os.Process;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class um9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ en9 b;

    public /* synthetic */ um9(en9 en9Var, byte b) {
        this.a = b;
        this.b = en9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        en9 en9Var;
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
                en9Var = this.b;
                en9Var.getClass();
                MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
                boolean z2 = false;
                while (!z2) {
                    try {
                        try {
                        } finally {
                        }
                    } catch (RuntimeException e) {
                        if (en9Var.w) {
                            en9Var.g.a("video drain failed while stopping", e);
                        } else {
                            en9Var.q(e);
                        }
                    }
                    if (en9Var.x) {
                        return;
                    }
                    int dequeueOutputBuffer = en9Var.o.dequeueOutputBuffer(bufferInfo, 10000L);
                    if (dequeueOutputBuffer == -2) {
                        en9Var.u(en9Var.o.getOutputFormat(), true);
                    } else if (dequeueOutputBuffer >= 0) {
                        if (bufferInfo.size > 0 && (bufferInfo.flags & 2) == 0) {
                            if (bufferInfo.presentationTimeUs < en9Var.C) {
                                en9Var.J++;
                                en9Var.H += bufferInfo.size;
                                en9Var.o(true, bufferInfo);
                                en9Var.n(bufferInfo.presentationTimeUs);
                                en9Var.x(true, en9Var.o.getOutputBuffer(dequeueOutputBuffer), bufferInfo);
                            } else {
                                en9Var.c0++;
                            }
                        }
                        z2 = (bufferInfo.flags & 4) != 0;
                        en9Var.o.releaseOutputBuffer(dequeueOutputBuffer, false);
                    }
                }
                return;
            default:
                en9Var = this.b;
                en9Var.getClass();
                Process.setThreadPriority(-16);
                MediaCodec.BufferInfo bufferInfo2 = new MediaCodec.BufferInfo();
                long j2 = Long.MIN_VALUE;
                boolean z3 = false;
                long j3 = Long.MIN_VALUE;
                long j4 = 0;
                while (!z) {
                    try {
                        try {
                            if (!en9Var.x) {
                                z = en9Var.d(bufferInfo2, z3 ? 10000L : 0L);
                                if (!z) {
                                    if (!z3 && (dequeueInputBuffer = en9Var.p.dequeueInputBuffer(10000L)) >= 0) {
                                        if (en9Var.w) {
                                            en9Var.p.queueInputBuffer(dequeueInputBuffer, 0, 0, j3 == j2 ? 0L : j3 + ((1000000 * j4) / 48000), 4);
                                            z3 = true;
                                        } else {
                                            ByteBuffer inputBuffer = en9Var.p.getInputBuffer(dequeueInputBuffer);
                                            if (inputBuffer == null) {
                                                en9Var.p.queueInputBuffer(dequeueInputBuffer, 0, 0, 0L, 0);
                                            } else {
                                                inputBuffer.clear();
                                                j = j2;
                                                int read = en9Var.q.read(inputBuffer, Math.min(inputBuffer.remaining(), 2048));
                                                if (read <= 0) {
                                                    if (read < 0) {
                                                        int i = en9Var.Y + 1;
                                                        en9Var.Y = i;
                                                        if (read == -6 || i >= 3) {
                                                            throw new IllegalStateException("AudioRecord read failed: " + read);
                                                        }
                                                    } else {
                                                        en9Var.Z++;
                                                    }
                                                    en9Var.p.queueInputBuffer(dequeueInputBuffer, 0, 0, j3 == j ? 0L : j3 + ((1000000 * j4) / 48000), 0);
                                                } else {
                                                    int i2 = read / 2;
                                                    if (j3 == j) {
                                                        long t = en9Var.t(i2);
                                                        fn9 fn9Var = en9Var.g;
                                                        StringBuilder sb = new StringBuilder();
                                                        sb.append("first audio input: basePtsUs=");
                                                        sb.append(t);
                                                        sb.append(", frames=");
                                                        sb.append(i2);
                                                        sb.append(", timestampSource=");
                                                        sb.append(Build.VERSION.SDK_INT >= 24 ? "AudioTimestamp" : "read completion");
                                                        fn9Var.b(sb.toString());
                                                        j3 = t;
                                                    }
                                                    en9Var.p.queueInputBuffer(dequeueInputBuffer, 0, i2 << 1, j3 + ((1000000 * j4) / 48000), 0);
                                                    j4 += i2;
                                                    en9Var.i();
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
                            if (en9Var.w) {
                                en9Var.g.a("audio capture failed while stopping", e2);
                            } else {
                                en9Var.q(e2);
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
