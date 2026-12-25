// default package

import android.os.Handler;
import java.util.ArrayList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class q3a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c4a b;

    public /* synthetic */ q3a(c4a c4aVar, byte b) {
        this.a = b;
        this.b = c4aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        u4a u4aVar;
        byte b = this.a;
        c4a c4aVar = this.b;
        switch (b) {
            case 0:
                c4aVar.V = false;
                c4aVar.f();
                e4a e4aVar = c4aVar.w;
                if (e4aVar != null) {
                    long r = e4aVar.r();
                    u4a u4aVar2 = c4aVar.v;
                    if (u4aVar2 != null && r != Long.MAX_VALUE) {
                        u4aVar2.A = Math.max(0L, r) * 1000;
                        Handler handler = u4aVar2.E;
                        if (handler != null) {
                            handler.removeCallbacks(u4aVar2.d1);
                        }
                    }
                }
                ArrayList P = c4aVar.P();
                e4a e4aVar2 = c4aVar.w;
                if (e4aVar2 != null) {
                    e4aVar2.w();
                    c4aVar.w = null;
                }
                c4aVar.Z = false;
                f6a f6aVar = (f6a) c4aVar.k.b;
                f6aVar.i.post(new q5a(f6aVar, (byte) 3));
                c4aVar.m(P);
                break;
            case 1:
                c4aVar.K();
                break;
            case 2:
                c4aVar.r();
                break;
            case 3:
                int x = c4aVar.x();
                if (x != c4aVar.F0 && (u4aVar = c4aVar.v) != null) {
                    c4aVar.F0 = x;
                    u4aVar.X0 = x;
                    Handler handler2 = u4aVar.E;
                    if (u4aVar.W0 && handler2 != null) {
                        handler2.post(new pr7((Object) u4aVar, x, (byte) 19));
                    }
                    c4aVar.j.b("display rotation applied: degrees=" + x);
                    break;
                }
                break;
            case 4:
                c4aVar.f0();
                break;
            case 5:
                c4aVar.e0 = true;
                Handler handler3 = c4aVar.n;
                if (handler3 != null) {
                    handler3.post(new q3a(c4aVar, (byte) 6));
                    break;
                }
                break;
            case 6:
                c4aVar.Z();
                break;
            case 7:
                e4a e4aVar3 = c4aVar.x;
                if (c4aVar.V && !c4aVar.Z && e4aVar3 != null && c4aVar.w == e4aVar3) {
                    c4aVar.x = null;
                    c4aVar.R(new IllegalStateException("Timed out waiting for synchronized audio and video start"));
                    break;
                }
                break;
            case 8:
                if (c4aVar.V && !c4aVar.Z && !c4aVar.e0 && c4aVar.z != null) {
                    c4aVar.j.b("active camera first frame timeout: dualActive=" + c4aVar.n0 + ", captureFrames=" + c4aVar.b1 + ", retried=" + c4aVar.f0 + ", segmentElapsedMs=" + c4a.y(c4aVar.G0));
                    if (!c4aVar.f0) {
                        c4aVar.f0 = true;
                        if (!c4aVar.n0) {
                            c4aVar.j("active camera delivered no frames", null);
                            break;
                        } else {
                            c4aVar.z("active camera delivered no frames", null, false);
                            break;
                        }
                    } else {
                        c4aVar.R(new IllegalStateException("The camera delivered no frames"));
                        break;
                    }
                }
                break;
            default:
                if (c4aVar.n0 && c4aVar.M > 0.0f) {
                    if (c4aVar.V && !c4aVar.W && c4aVar.z != null && c4aVar.p0) {
                        c4aVar.o0 = true;
                        c4aVar.w("zoom requested", null, 5);
                        break;
                    }
                } else {
                    c4aVar.a();
                    break;
                }
                break;
        }
    }
}
