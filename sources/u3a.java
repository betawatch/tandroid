// default package

import android.media.MediaCodec;
import android.os.Build;
import android.os.Bundle;
import android.os.Process;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class u3a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e4a b;

    public /* synthetic */ u3a(e4a e4aVar, byte b) {
        this.a = b;
        this.b = e4aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        e4a e4aVar;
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
                e4aVar = this.b;
                e4aVar.getClass();
                MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
                boolean z2 = false;
                while (!z2) {
                    try {
                        try {
                        } finally {
                        }
                    } catch (RuntimeException e) {
                        if (e4aVar.w) {
                            e4aVar.g.a("video drain failed while stopping", e);
                        } else {
                            e4aVar.q(e);
                        }
                    }
                    if (e4aVar.x) {
                        return;
                    }
                    int dequeueOutputBuffer = e4aVar.o.dequeueOutputBuffer(bufferInfo, 10000L);
                    if (dequeueOutputBuffer == -2) {
                        e4aVar.u(e4aVar.o.getOutputFormat(), true);
                    } else if (dequeueOutputBuffer >= 0) {
                        if (bufferInfo.size > 0 && (bufferInfo.flags & 2) == 0) {
                            if (bufferInfo.presentationTimeUs < e4aVar.C) {
                                e4aVar.J++;
                                e4aVar.H += bufferInfo.size;
                                e4aVar.o(true, bufferInfo);
                                e4aVar.n(bufferInfo.presentationTimeUs);
                                e4aVar.x(true, e4aVar.o.getOutputBuffer(dequeueOutputBuffer), bufferInfo);
                            } else {
                                e4aVar.c0++;
                            }
                        }
                        z2 = (bufferInfo.flags & 4) != 0;
                        e4aVar.o.releaseOutputBuffer(dequeueOutputBuffer, false);
                    }
                }
                return;
            default:
                e4aVar = this.b;
                e4aVar.getClass();
                Process.setThreadPriority(-16);
                MediaCodec.BufferInfo bufferInfo2 = new MediaCodec.BufferInfo();
                long j2 = Long.MIN_VALUE;
                boolean z3 = false;
                long j3 = Long.MIN_VALUE;
                long j4 = 0;
                while (!z) {
                    try {
                        try {
                            if (!e4aVar.x) {
                                z = e4aVar.d(bufferInfo2, z3 ? 10000L : 0L);
                                if (!z) {
                                    if (!z3 && (dequeueInputBuffer = e4aVar.p.dequeueInputBuffer(10000L)) >= 0) {
                                        if (e4aVar.w) {
                                            e4aVar.p.queueInputBuffer(dequeueInputBuffer, 0, 0, j3 == j2 ? 0L : j3 + ((1000000 * j4) / 48000), 4);
                                            z3 = true;
                                        } else {
                                            ByteBuffer inputBuffer = e4aVar.p.getInputBuffer(dequeueInputBuffer);
                                            if (inputBuffer == null) {
                                                e4aVar.p.queueInputBuffer(dequeueInputBuffer, 0, 0, 0L, 0);
                                            } else {
                                                inputBuffer.clear();
                                                j = j2;
                                                int read = e4aVar.q.read(inputBuffer, Math.min(inputBuffer.remaining(), 2048));
                                                if (read <= 0) {
                                                    if (read < 0) {
                                                        int i = e4aVar.Y + 1;
                                                        e4aVar.Y = i;
                                                        if (read == -6 || i >= 3) {
                                                            throw new IllegalStateException("AudioRecord read failed: " + read);
                                                        }
                                                    } else {
                                                        e4aVar.Z++;
                                                    }
                                                    e4aVar.p.queueInputBuffer(dequeueInputBuffer, 0, 0, j3 == j ? 0L : j3 + ((1000000 * j4) / 48000), 0);
                                                } else {
                                                    int i2 = read / 2;
                                                    if (j3 == j) {
                                                        long t = e4aVar.t(i2);
                                                        f4a f4aVar = e4aVar.g;
                                                        StringBuilder sb = new StringBuilder();
                                                        sb.append("first audio input: basePtsUs=");
                                                        sb.append(t);
                                                        sb.append(", frames=");
                                                        sb.append(i2);
                                                        sb.append(", timestampSource=");
                                                        sb.append(Build.VERSION.SDK_INT >= 24 ? "AudioTimestamp" : "read completion");
                                                        f4aVar.b(sb.toString());
                                                        j3 = t;
                                                    }
                                                    e4aVar.p.queueInputBuffer(dequeueInputBuffer, 0, i2 << 1, j3 + ((1000000 * j4) / 48000), 0);
                                                    j4 += i2;
                                                    e4aVar.i();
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
                            if (e4aVar.w) {
                                e4aVar.g.a("audio capture failed while stopping", e2);
                            } else {
                                e4aVar.q(e2);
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
