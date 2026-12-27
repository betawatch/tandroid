// default package

import android.os.Handler;
import java.util.ArrayList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class k4a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w4a b;

    public /* synthetic */ k4a(w4a w4aVar, byte b) {
        this.a = b;
        this.b = w4aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m5a m5aVar;
        byte b = this.a;
        w4a w4aVar = this.b;
        switch (b) {
            case 0:
                w4aVar.V = false;
                w4aVar.f();
                y4a y4aVar = w4aVar.w;
                if (y4aVar != null) {
                    long r = y4aVar.r();
                    m5a m5aVar2 = w4aVar.v;
                    if (m5aVar2 != null && r != Long.MAX_VALUE) {
                        m5aVar2.A = Math.max(0L, r) * 1000;
                        Handler handler = m5aVar2.E;
                        if (handler != null) {
                            handler.removeCallbacks(m5aVar2.d1);
                        }
                    }
                }
                ArrayList P = w4aVar.P();
                y4a y4aVar2 = w4aVar.w;
                if (y4aVar2 != null) {
                    y4aVar2.w();
                    w4aVar.w = null;
                }
                w4aVar.Z = false;
                y6a y6aVar = (y6a) w4aVar.k.b;
                y6aVar.i.post(new i6a(y6aVar, (byte) 3));
                w4aVar.m(P);
                break;
            case 1:
                w4aVar.K();
                break;
            case 2:
                w4aVar.r();
                break;
            case 3:
                int x = w4aVar.x();
                if (x != w4aVar.F0 && (m5aVar = w4aVar.v) != null) {
                    w4aVar.F0 = x;
                    m5aVar.X0 = x;
                    Handler handler2 = m5aVar.E;
                    if (m5aVar.W0 && handler2 != null) {
                        handler2.post(new xr7((Object) m5aVar, x, (byte) 19));
                    }
                    w4aVar.j.b("display rotation applied: degrees=" + x);
                    break;
                }
                break;
            case 4:
                w4aVar.f0();
                break;
            case 5:
                w4aVar.e0 = true;
                Handler handler3 = w4aVar.n;
                if (handler3 != null) {
                    handler3.post(new k4a(w4aVar, (byte) 6));
                    break;
                }
                break;
            case 6:
                w4aVar.Z();
                break;
            case 7:
                y4a y4aVar3 = w4aVar.x;
                if (w4aVar.V && !w4aVar.Z && y4aVar3 != null && w4aVar.w == y4aVar3) {
                    w4aVar.x = null;
                    w4aVar.R(new IllegalStateException("Timed out waiting for synchronized audio and video start"));
                    break;
                }
                break;
            case 8:
                if (w4aVar.V && !w4aVar.Z && !w4aVar.e0 && w4aVar.z != null) {
                    w4aVar.j.b("active camera first frame timeout: dualActive=" + w4aVar.n0 + ", captureFrames=" + w4aVar.b1 + ", retried=" + w4aVar.f0 + ", segmentElapsedMs=" + w4a.y(w4aVar.G0));
                    if (!w4aVar.f0) {
                        w4aVar.f0 = true;
                        if (!w4aVar.n0) {
                            w4aVar.j("active camera delivered no frames", null);
                            break;
                        } else {
                            w4aVar.z("active camera delivered no frames", null, false);
                            break;
                        }
                    } else {
                        w4aVar.R(new IllegalStateException("The camera delivered no frames"));
                        break;
                    }
                }
                break;
            default:
                if (w4aVar.n0 && w4aVar.M > 0.0f) {
                    if (w4aVar.V && !w4aVar.W && w4aVar.z != null && w4aVar.p0) {
                        w4aVar.o0 = true;
                        w4aVar.w("zoom requested", null, 5);
                        break;
                    }
                } else {
                    w4aVar.a();
                    break;
                }
                break;
        }
    }
}
