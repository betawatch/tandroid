// default package

import android.media.MediaCodec;
import android.os.Build;
import android.os.Bundle;
import android.os.Process;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class g3a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q3a b;

    public /* synthetic */ g3a(q3a q3aVar, byte b) {
        this.a = b;
        this.b = q3aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        q3a q3aVar;
        long j;
        boolean z = false;
        switch (this.a) {
            case 0:
                MediaCodec mediaCodec = this.b.n;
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
                q3aVar = this.b;
                q3aVar.getClass();
                MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
                boolean z2 = false;
                while (!z2) {
                    try {
                        try {
                        } catch (RuntimeException e) {
                            if (q3aVar.v) {
                                q3aVar.f.a("video drain failed while stopping", e);
                            } else {
                                q3aVar.q(e);
                            }
                        }
                        if (q3aVar.w) {
                            return;
                        }
                        int dequeueOutputBuffer = q3aVar.n.dequeueOutputBuffer(bufferInfo, 10000L);
                        if (dequeueOutputBuffer == -2) {
                            q3aVar.u(q3aVar.n.getOutputFormat(), true);
                        } else if (dequeueOutputBuffer >= 0) {
                            if (bufferInfo.size > 0 && (bufferInfo.flags & 2) == 0) {
                                if (bufferInfo.presentationTimeUs < q3aVar.B) {
                                    q3aVar.I++;
                                    q3aVar.G += bufferInfo.size;
                                    q3aVar.o(true, bufferInfo);
                                    q3aVar.n(bufferInfo.presentationTimeUs);
                                    q3aVar.x(true, q3aVar.n.getOutputBuffer(dequeueOutputBuffer), bufferInfo);
                                } else {
                                    q3aVar.b0++;
                                }
                            }
                            z2 = (bufferInfo.flags & 4) != 0;
                            q3aVar.n.releaseOutputBuffer(dequeueOutputBuffer, false);
                        }
                    } finally {
                    }
                }
                return;
            default:
                q3aVar = this.b;
                q3aVar.getClass();
                Process.setThreadPriority(-16);
                MediaCodec.BufferInfo bufferInfo2 = new MediaCodec.BufferInfo();
                long j2 = Long.MIN_VALUE;
                boolean z3 = false;
                long j3 = Long.MIN_VALUE;
                long j4 = 0;
                while (!z) {
                    try {
                        try {
                            if (!q3aVar.w) {
                                z = q3aVar.d(bufferInfo2, z3 ? 10000L : 0L);
                                if (!z) {
                                    int dequeueInputBuffer = q3aVar.o.dequeueInputBuffer(10000L);
                                    if (dequeueInputBuffer >= 0) {
                                        if (q3aVar.v) {
                                            q3aVar.o.queueInputBuffer(dequeueInputBuffer, 0, 0, j3 == j2 ? 0L : j3 + ((1000000 * j4) / 48000), 4);
                                            z3 = true;
                                        } else {
                                            ByteBuffer inputBuffer = q3aVar.o.getInputBuffer(dequeueInputBuffer);
                                            if (inputBuffer == null) {
                                                q3aVar.o.queueInputBuffer(dequeueInputBuffer, 0, 0, 0L, 0);
                                            } else {
                                                inputBuffer.clear();
                                                j = j2;
                                                int read = q3aVar.p.read(inputBuffer, Math.min(inputBuffer.remaining(), 2048));
                                                if (read <= 0) {
                                                    if (read < 0) {
                                                        int i = q3aVar.X + 1;
                                                        q3aVar.X = i;
                                                        if (read == -6 || i >= 3) {
                                                            throw new IllegalStateException("AudioRecord read failed: " + read);
                                                        }
                                                    } else {
                                                        q3aVar.Y++;
                                                    }
                                                    q3aVar.o.queueInputBuffer(dequeueInputBuffer, 0, 0, j3 == j ? 0L : j3 + ((1000000 * j4) / 48000), 0);
                                                } else {
                                                    int i2 = read / 2;
                                                    if (j3 == j) {
                                                        long t = q3aVar.t(i2);
                                                        r3a r3aVar = q3aVar.f;
                                                        StringBuilder sb = new StringBuilder();
                                                        sb.append("first audio input: basePtsUs=");
                                                        sb.append(t);
                                                        sb.append(", frames=");
                                                        sb.append(i2);
                                                        sb.append(", timestampSource=");
                                                        sb.append(Build.VERSION.SDK_INT >= 24 ? "AudioTimestamp" : "read completion");
                                                        r3aVar.b(sb.toString());
                                                        j3 = t;
                                                    }
                                                    q3aVar.o.queueInputBuffer(dequeueInputBuffer, 0, i2 << 1, j3 + ((1000000 * j4) / 48000), 0);
                                                    j4 += i2;
                                                    q3aVar.i();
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
                            if (q3aVar.v) {
                                q3aVar.f.a("audio capture failed while stopping", e2);
                            } else {
                                q3aVar.q(e2);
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
