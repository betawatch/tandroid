// default package

import android.media.MediaCodec;
import android.os.Build;
import android.os.Bundle;
import android.os.Process;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class p3a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z3a b;

    public /* synthetic */ p3a(z3a z3aVar, byte b) {
        this.a = b;
        this.b = z3aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        z3a z3aVar;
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
                z3aVar = this.b;
                z3aVar.getClass();
                MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
                boolean z2 = false;
                while (!z2) {
                    try {
                        try {
                        } finally {
                        }
                    } catch (RuntimeException e) {
                        if (z3aVar.w) {
                            z3aVar.g.a("video drain failed while stopping", e);
                        } else {
                            z3aVar.q(e);
                        }
                    }
                    if (z3aVar.x) {
                        return;
                    }
                    int dequeueOutputBuffer = z3aVar.o.dequeueOutputBuffer(bufferInfo, 10000L);
                    if (dequeueOutputBuffer == -2) {
                        z3aVar.u(z3aVar.o.getOutputFormat(), true);
                    } else if (dequeueOutputBuffer >= 0) {
                        if (bufferInfo.size > 0 && (bufferInfo.flags & 2) == 0) {
                            if (bufferInfo.presentationTimeUs < z3aVar.C) {
                                z3aVar.J++;
                                z3aVar.H += bufferInfo.size;
                                z3aVar.o(true, bufferInfo);
                                z3aVar.n(bufferInfo.presentationTimeUs);
                                z3aVar.x(true, z3aVar.o.getOutputBuffer(dequeueOutputBuffer), bufferInfo);
                            } else {
                                z3aVar.c0++;
                            }
                        }
                        z2 = (bufferInfo.flags & 4) != 0;
                        z3aVar.o.releaseOutputBuffer(dequeueOutputBuffer, false);
                    }
                }
                return;
            default:
                z3aVar = this.b;
                z3aVar.getClass();
                Process.setThreadPriority(-16);
                MediaCodec.BufferInfo bufferInfo2 = new MediaCodec.BufferInfo();
                long j2 = Long.MIN_VALUE;
                boolean z3 = false;
                long j3 = Long.MIN_VALUE;
                long j4 = 0;
                while (!z) {
                    try {
                        try {
                            if (!z3aVar.x) {
                                z = z3aVar.d(bufferInfo2, z3 ? 10000L : 0L);
                                if (!z) {
                                    if (!z3 && (dequeueInputBuffer = z3aVar.p.dequeueInputBuffer(10000L)) >= 0) {
                                        if (z3aVar.w) {
                                            z3aVar.p.queueInputBuffer(dequeueInputBuffer, 0, 0, j3 == j2 ? 0L : j3 + ((1000000 * j4) / 48000), 4);
                                            z3 = true;
                                        } else {
                                            ByteBuffer inputBuffer = z3aVar.p.getInputBuffer(dequeueInputBuffer);
                                            if (inputBuffer == null) {
                                                z3aVar.p.queueInputBuffer(dequeueInputBuffer, 0, 0, 0L, 0);
                                            } else {
                                                inputBuffer.clear();
                                                j = j2;
                                                int read = z3aVar.q.read(inputBuffer, Math.min(inputBuffer.remaining(), 2048));
                                                if (read <= 0) {
                                                    if (read < 0) {
                                                        int i = z3aVar.Y + 1;
                                                        z3aVar.Y = i;
                                                        if (read == -6 || i >= 3) {
                                                            throw new IllegalStateException("AudioRecord read failed: " + read);
                                                        }
                                                    } else {
                                                        z3aVar.Z++;
                                                    }
                                                    z3aVar.p.queueInputBuffer(dequeueInputBuffer, 0, 0, j3 == j ? 0L : j3 + ((1000000 * j4) / 48000), 0);
                                                } else {
                                                    int i2 = read / 2;
                                                    if (j3 == j) {
                                                        long t = z3aVar.t(i2);
                                                        a4a a4aVar = z3aVar.g;
                                                        StringBuilder sb = new StringBuilder();
                                                        sb.append("first audio input: basePtsUs=");
                                                        sb.append(t);
                                                        sb.append(", frames=");
                                                        sb.append(i2);
                                                        sb.append(", timestampSource=");
                                                        sb.append(Build.VERSION.SDK_INT >= 24 ? "AudioTimestamp" : "read completion");
                                                        a4aVar.b(sb.toString());
                                                        j3 = t;
                                                    }
                                                    z3aVar.p.queueInputBuffer(dequeueInputBuffer, 0, i2 << 1, j3 + ((1000000 * j4) / 48000), 0);
                                                    j4 += i2;
                                                    z3aVar.i();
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
                            if (z3aVar.w) {
                                z3aVar.g.a("audio capture failed while stopping", e2);
                            } else {
                                z3aVar.q(e2);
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
