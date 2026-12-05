// default package

import android.os.Handler;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ut9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fu9 b;

    public /* synthetic */ ut9(fu9 fu9Var, byte b) {
        this.a = b;
        this.b = fu9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ou9 ou9Var;
        byte b = this.a;
        fu9 fu9Var = this.b;
        switch (b) {
            case 0:
                fu9Var.U = false;
                fu9Var.f();
                iu9 iu9Var = fu9Var.w;
                if (iu9Var != null) {
                    long p = iu9Var.p();
                    ou9 ou9Var2 = fu9Var.v;
                    if (ou9Var2 != null && p != Long.MAX_VALUE) {
                        ou9Var2.q = Math.max(0L, p) * 1000;
                        Handler handler = ou9Var2.u;
                        if (handler != null) {
                            handler.removeCallbacks(ou9Var2.y0);
                        }
                    }
                }
                fu9Var.k();
                iu9 iu9Var2 = fu9Var.w;
                if (iu9Var2 != null) {
                    iu9Var2.u();
                    fu9Var.w = null;
                }
                fu9Var.Y = false;
                yv9 yv9Var = (yv9) fu9Var.k.b;
                yv9Var.i.post(new jv9(yv9Var, (byte) 3));
                break;
            case 1:
                fu9Var.H();
                break;
            case 2:
                fu9Var.r();
                break;
            case 3:
                int x = fu9Var.x();
                if (x != fu9Var.D0 && (ou9Var = fu9Var.v) != null) {
                    fu9Var.D0 = x;
                    ou9Var.s0 = x;
                    Handler handler2 = ou9Var.u;
                    if (ou9Var.r0 && handler2 != null) {
                        handler2.post(new yi7((Object) ou9Var, x, (byte) 18));
                    }
                    fu9Var.j.b("display rotation applied: degrees=" + x);
                    break;
                }
                break;
            case 4:
                fu9Var.c0();
                break;
            case 5:
                fu9Var.d0 = true;
                Handler handler3 = fu9Var.n;
                if (handler3 != null) {
                    handler3.post(new ut9(fu9Var, (byte) 6));
                    break;
                }
                break;
            case 6:
                fu9Var.W();
                break;
            case 7:
                iu9 iu9Var3 = fu9Var.x;
                if (fu9Var.U && !fu9Var.Y && iu9Var3 != null && fu9Var.w == iu9Var3) {
                    fu9Var.x = null;
                    fu9Var.N(new IllegalStateException("Timed out waiting for synchronized audio and video start"));
                    break;
                }
                break;
            case 8:
                if (fu9Var.U && !fu9Var.Y && !fu9Var.d0 && fu9Var.z != null) {
                    fu9Var.j.b("active camera first frame timeout: dualActive=" + fu9Var.m0 + ", captureFrames=" + fu9Var.Z0 + ", retried=" + fu9Var.e0 + ", segmentElapsedMs=" + fu9.y(fu9Var.E0));
                    if (!fu9Var.e0) {
                        fu9Var.e0 = true;
                        if (!fu9Var.m0) {
                            fu9Var.j("active camera delivered no frames", null);
                            break;
                        } else {
                            fu9Var.z("active camera delivered no frames", null, false);
                            break;
                        }
                    }
                }
                break;
            default:
                if (fu9Var.m0 && fu9Var.M > 0.0f) {
                    if (fu9Var.U && !fu9Var.V && fu9Var.z != null && fu9Var.n0) {
                        fu9Var.w("zoom requested", null, 5);
                        break;
                    }
                } else {
                    fu9Var.a();
                    break;
                }
                break;
        }
    }
}
