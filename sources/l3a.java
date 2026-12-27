// default package

import android.os.Handler;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class l3a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x3a b;

    public /* synthetic */ l3a(x3a x3aVar, byte b) {
        this.a = b;
        this.b = x3aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        n4a n4aVar;
        byte b = this.a;
        x3a x3aVar = this.b;
        switch (b) {
            case 0:
                x3aVar.V = false;
                x3aVar.f();
                z3a z3aVar = x3aVar.w;
                if (z3aVar != null) {
                    long r = z3aVar.r();
                    n4a n4aVar2 = x3aVar.v;
                    if (n4aVar2 != null && r != Long.MAX_VALUE) {
                        n4aVar2.A = Math.max(0L, r) * 1000;
                        Handler handler = n4aVar2.E;
                        if (handler != null) {
                            handler.removeCallbacks(n4aVar2.d1);
                        }
                    }
                }
                ArrayList P = x3aVar.P();
                z3a z3aVar2 = x3aVar.w;
                if (z3aVar2 != null) {
                    z3aVar2.w();
                    x3aVar.w = null;
                }
                x3aVar.Z = false;
                y5a y5aVar = (y5a) x3aVar.k.b;
                y5aVar.i.post(new j5a(y5aVar, (byte) 3));
                x3aVar.m(P);
                break;
            case 1:
                x3aVar.K();
                break;
            case 2:
                x3aVar.r();
                break;
            case 3:
                int x = x3aVar.x();
                if (x != x3aVar.F0 && (n4aVar = x3aVar.v) != null) {
                    x3aVar.F0 = x;
                    n4aVar.X0 = x;
                    Handler handler2 = n4aVar.E;
                    if (n4aVar.W0 && handler2 != null) {
                        handler2.post(new jr7((Object) n4aVar, x, (byte) 19));
                    }
                    x3aVar.j.b("display rotation applied: degrees=" + x);
                    break;
                }
                break;
            case 4:
                x3aVar.f0();
                break;
            case 5:
                x3aVar.e0 = true;
                Handler handler3 = x3aVar.n;
                if (handler3 != null) {
                    handler3.post(new l3a(x3aVar, (byte) 6));
                    break;
                }
                break;
            case 6:
                x3aVar.Z();
                break;
            case 7:
                z3a z3aVar3 = x3aVar.x;
                if (x3aVar.V && !x3aVar.Z && z3aVar3 != null && x3aVar.w == z3aVar3) {
                    x3aVar.x = null;
                    x3aVar.R(new IllegalStateException("Timed out waiting for synchronized audio and video start"));
                    break;
                }
                break;
            case 8:
                if (x3aVar.V && !x3aVar.Z && !x3aVar.e0 && x3aVar.z != null) {
                    x3aVar.j.b("active camera first frame timeout: dualActive=" + x3aVar.n0 + ", captureFrames=" + x3aVar.b1 + ", retried=" + x3aVar.f0 + ", segmentElapsedMs=" + x3a.y(x3aVar.G0));
                    if (!x3aVar.f0) {
                        x3aVar.f0 = true;
                        if (!x3aVar.n0) {
                            x3aVar.j("active camera delivered no frames", null);
                            break;
                        } else {
                            x3aVar.z("active camera delivered no frames", null, false);
                            break;
                        }
                    } else {
                        x3aVar.R(new IllegalStateException("The camera delivered no frames"));
                        break;
                    }
                }
                break;
            default:
                if (x3aVar.n0 && x3aVar.M > 0.0f) {
                    if (x3aVar.V && !x3aVar.W && x3aVar.z != null && x3aVar.p0) {
                        x3aVar.o0 = true;
                        x3aVar.w("zoom requested", null, 5);
                        break;
                    }
                } else {
                    x3aVar.a();
                    break;
                }
                break;
        }
    }
}
