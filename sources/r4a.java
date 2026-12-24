// default package

import android.os.Handler;
import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class r4a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d5a b;

    public /* synthetic */ r4a(d5a d5aVar, byte b) {
        this.a = b;
        this.b = d5aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        v5a v5aVar;
        byte b = this.a;
        d5a d5aVar = this.b;
        switch (b) {
            case 0:
                d5aVar.V = false;
                d5aVar.f();
                f5a f5aVar = d5aVar.w;
                if (f5aVar != null) {
                    long r = f5aVar.r();
                    v5a v5aVar2 = d5aVar.v;
                    if (v5aVar2 != null && r != Long.MAX_VALUE) {
                        v5aVar2.A = Math.max(0L, r) * 1000;
                        Handler handler = v5aVar2.E;
                        if (handler != null) {
                            handler.removeCallbacks(v5aVar2.d1);
                        }
                    }
                }
                ArrayList N = d5aVar.N();
                f5a f5aVar2 = d5aVar.w;
                if (f5aVar2 != null) {
                    f5aVar2.w();
                    d5aVar.w = null;
                }
                d5aVar.Z = false;
                f7a f7aVar = (f7a) d5aVar.k.b;
                f7aVar.i.post(new r6a(f7aVar, (byte) 3));
                d5aVar.m(N);
                break;
            case 1:
                d5aVar.I();
                break;
            case 2:
                d5aVar.r();
                break;
            case 3:
                int x = d5aVar.x();
                if (x != d5aVar.E0 && (v5aVar = d5aVar.v) != null) {
                    d5aVar.E0 = x;
                    v5aVar.X0 = x;
                    Handler handler2 = v5aVar.E;
                    if (v5aVar.W0 && handler2 != null) {
                        handler2.post(new ds7((Object) v5aVar, x, (byte) 19));
                    }
                    d5aVar.j.b("display rotation applied: degrees=" + x);
                    break;
                }
                break;
            case 4:
                d5aVar.d0();
                break;
            case 5:
                d5aVar.e0 = true;
                Handler handler3 = d5aVar.n;
                if (handler3 != null) {
                    handler3.post(new r4a(d5aVar, (byte) 6));
                    break;
                }
                break;
            case 6:
                d5aVar.X();
                break;
            case 7:
                f5a f5aVar3 = d5aVar.x;
                if (d5aVar.V && !d5aVar.Z && f5aVar3 != null && d5aVar.w == f5aVar3) {
                    d5aVar.x = null;
                    d5aVar.P(new IllegalStateException("Timed out waiting for synchronized audio and video start"));
                    break;
                }
                break;
            case 8:
                if (d5aVar.V && !d5aVar.Z && !d5aVar.e0 && d5aVar.z != null) {
                    d5aVar.j.b("active camera first frame timeout: dualActive=" + d5aVar.n0 + ", captureFrames=" + d5aVar.a1 + ", retried=" + d5aVar.f0 + ", segmentElapsedMs=" + d5a.y(d5aVar.F0));
                    if (!d5aVar.f0) {
                        d5aVar.f0 = true;
                        if (!d5aVar.n0) {
                            d5aVar.j("active camera delivered no frames", null);
                            break;
                        } else {
                            d5aVar.z("active camera delivered no frames", null, false);
                            break;
                        }
                    }
                }
                break;
            default:
                if (d5aVar.n0 && d5aVar.M > 0.0f) {
                    if (d5aVar.V && !d5aVar.W && d5aVar.z != null && d5aVar.o0) {
                        d5aVar.w("zoom requested", null, 5);
                        break;
                    }
                } else {
                    d5aVar.a();
                    break;
                }
                break;
        }
    }
}
