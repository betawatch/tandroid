// default package

import android.media.MediaCodec;
import android.os.Build;
import android.os.Bundle;
import android.os.Process;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class o4a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y4a b;

    public /* synthetic */ o4a(y4a y4aVar, byte b) {
        this.a = b;
        this.b = y4aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        y4a y4aVar;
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
                y4aVar = this.b;
                y4aVar.getClass();
                MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
                boolean z2 = false;
                while (!z2) {
                    try {
                        try {
                        } finally {
                        }
                    } catch (RuntimeException e) {
                        if (y4aVar.w) {
                            y4aVar.g.a("video drain failed while stopping", e);
                        } else {
                            y4aVar.q(e);
                        }
                    }
                    if (y4aVar.x) {
                        return;
                    }
                    int dequeueOutputBuffer = y4aVar.o.dequeueOutputBuffer(bufferInfo, 10000L);
                    if (dequeueOutputBuffer == -2) {
                        y4aVar.u(y4aVar.o.getOutputFormat(), true);
                    } else if (dequeueOutputBuffer >= 0) {
                        if (bufferInfo.size > 0 && (bufferInfo.flags & 2) == 0) {
                            if (bufferInfo.presentationTimeUs < y4aVar.C) {
                                y4aVar.J++;
                                y4aVar.H += bufferInfo.size;
                                y4aVar.o(true, bufferInfo);
                                y4aVar.n(bufferInfo.presentationTimeUs);
                                y4aVar.x(true, y4aVar.o.getOutputBuffer(dequeueOutputBuffer), bufferInfo);
                            } else {
                                y4aVar.c0++;
                            }
                        }
                        z2 = (bufferInfo.flags & 4) != 0;
                        y4aVar.o.releaseOutputBuffer(dequeueOutputBuffer, false);
                    }
                }
                return;
            default:
                y4aVar = this.b;
                y4aVar.getClass();
                Process.setThreadPriority(-16);
                MediaCodec.BufferInfo bufferInfo2 = new MediaCodec.BufferInfo();
                long j2 = Long.MIN_VALUE;
                boolean z3 = false;
                long j3 = Long.MIN_VALUE;
                long j4 = 0;
                while (!z) {
                    try {
                        try {
                            if (!y4aVar.x) {
                                z = y4aVar.d(bufferInfo2, z3 ? 10000L : 0L);
                                if (!z) {
                                    if (!z3 && (dequeueInputBuffer = y4aVar.p.dequeueInputBuffer(10000L)) >= 0) {
                                        if (y4aVar.w) {
                                            y4aVar.p.queueInputBuffer(dequeueInputBuffer, 0, 0, j3 == j2 ? 0L : j3 + ((1000000 * j4) / 48000), 4);
                                            z3 = true;
                                        } else {
                                            ByteBuffer inputBuffer = y4aVar.p.getInputBuffer(dequeueInputBuffer);
                                            if (inputBuffer == null) {
                                                y4aVar.p.queueInputBuffer(dequeueInputBuffer, 0, 0, 0L, 0);
                                            } else {
                                                inputBuffer.clear();
                                                j = j2;
                                                int read = y4aVar.q.read(inputBuffer, Math.min(inputBuffer.remaining(), 2048));
                                                if (read <= 0) {
                                                    if (read < 0) {
                                                        int i = y4aVar.Y + 1;
                                                        y4aVar.Y = i;
                                                        if (read == -6 || i >= 3) {
                                                            throw new IllegalStateException("AudioRecord read failed: " + read);
                                                        }
                                                    } else {
                                                        y4aVar.Z++;
                                                    }
                                                    y4aVar.p.queueInputBuffer(dequeueInputBuffer, 0, 0, j3 == j ? 0L : j3 + ((1000000 * j4) / 48000), 0);
                                                } else {
                                                    int i2 = read / 2;
                                                    if (j3 == j) {
                                                        long t = y4aVar.t(i2);
                                                        z4a z4aVar = y4aVar.g;
                                                        StringBuilder sb = new StringBuilder();
                                                        sb.append("first audio input: basePtsUs=");
                                                        sb.append(t);
                                                        sb.append(", frames=");
                                                        sb.append(i2);
                                                        sb.append(", timestampSource=");
                                                        sb.append(Build.VERSION.SDK_INT >= 24 ? "AudioTimestamp" : "read completion");
                                                        z4aVar.b(sb.toString());
                                                        j3 = t;
                                                    }
                                                    y4aVar.p.queueInputBuffer(dequeueInputBuffer, 0, i2 << 1, j3 + ((1000000 * j4) / 48000), 0);
                                                    j4 += i2;
                                                    y4aVar.i();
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
                            if (y4aVar.w) {
                                y4aVar.g.a("audio capture failed while stopping", e2);
                            } else {
                                y4aVar.q(e2);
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
