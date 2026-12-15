// default package

import android.os.Handler;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class dw9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nw9 b;

    public /* synthetic */ dw9(nw9 nw9Var, byte b) {
        this.a = b;
        this.b = nw9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ww9 ww9Var;
        byte b = this.a;
        nw9 nw9Var = this.b;
        switch (b) {
            case 0:
                nw9Var.U = false;
                nw9Var.f();
                qw9 qw9Var = nw9Var.w;
                if (qw9Var != null) {
                    long p = qw9Var.p();
                    ww9 ww9Var2 = nw9Var.v;
                    if (ww9Var2 != null && p != Long.MAX_VALUE) {
                        ww9Var2.q = Math.max(0L, p) * 1000;
                        Handler handler = ww9Var2.u;
                        if (handler != null) {
                            handler.removeCallbacks(ww9Var2.y0);
                        }
                    }
                }
                nw9Var.k();
                qw9 qw9Var2 = nw9Var.w;
                if (qw9Var2 != null) {
                    qw9Var2.u();
                    nw9Var.w = null;
                }
                nw9Var.Y = false;
                gy9 gy9Var = (gy9) nw9Var.k.b;
                gy9Var.i.post(new rx9(gy9Var, (byte) 3));
                break;
            case 1:
                nw9Var.H();
                break;
            case 2:
                nw9Var.r();
                break;
            case 3:
                int x = nw9Var.x();
                if (x != nw9Var.D0 && (ww9Var = nw9Var.v) != null) {
                    nw9Var.D0 = x;
                    ww9Var.s0 = x;
                    Handler handler2 = ww9Var.u;
                    if (ww9Var.r0 && handler2 != null) {
                        handler2.post(new ki7((Object) ww9Var, x, (byte) 19));
                    }
                    nw9Var.j.b("display rotation applied: degrees=" + x);
                    break;
                }
                break;
            case 4:
                nw9Var.c0();
                break;
            case 5:
                nw9Var.d0 = true;
                Handler handler3 = nw9Var.n;
                if (handler3 != null) {
                    handler3.post(new dw9(nw9Var, (byte) 6));
                    break;
                }
                break;
            case 6:
                nw9Var.W();
                break;
            case 7:
                qw9 qw9Var3 = nw9Var.x;
                if (nw9Var.U && !nw9Var.Y && qw9Var3 != null && nw9Var.w == qw9Var3) {
                    nw9Var.x = null;
                    nw9Var.N(new IllegalStateException("Timed out waiting for synchronized audio and video start"));
                    break;
                }
                break;
            case 8:
                if (nw9Var.U && !nw9Var.Y && !nw9Var.d0 && nw9Var.z != null) {
                    nw9Var.j.b("active camera first frame timeout: dualActive=" + nw9Var.m0 + ", captureFrames=" + nw9Var.Z0 + ", retried=" + nw9Var.e0 + ", segmentElapsedMs=" + nw9.y(nw9Var.E0));
                    if (!nw9Var.e0) {
                        nw9Var.e0 = true;
                        if (!nw9Var.m0) {
                            nw9Var.j("active camera delivered no frames", null);
                            break;
                        } else {
                            nw9Var.z("active camera delivered no frames", null, false);
                            break;
                        }
                    }
                }
                break;
            default:
                if (nw9Var.m0 && nw9Var.M > 0.0f) {
                    if (nw9Var.U && !nw9Var.V && nw9Var.z != null && nw9Var.n0) {
                        nw9Var.w("zoom requested", null, 5);
                        break;
                    }
                } else {
                    nw9Var.a();
                    break;
                }
                break;
        }
    }
}
