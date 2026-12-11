// default package

import android.os.Handler;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class su9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cv9 b;

    public /* synthetic */ su9(cv9 cv9Var, byte b) {
        this.a = b;
        this.b = cv9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        lv9 lv9Var;
        byte b = this.a;
        cv9 cv9Var = this.b;
        switch (b) {
            case 0:
                cv9Var.U = false;
                cv9Var.f();
                fv9 fv9Var = cv9Var.w;
                if (fv9Var != null) {
                    long p = fv9Var.p();
                    lv9 lv9Var2 = cv9Var.v;
                    if (lv9Var2 != null && p != Long.MAX_VALUE) {
                        lv9Var2.q = Math.max(0L, p) * 1000;
                        Handler handler = lv9Var2.u;
                        if (handler != null) {
                            handler.removeCallbacks(lv9Var2.y0);
                        }
                    }
                }
                cv9Var.k();
                fv9 fv9Var2 = cv9Var.w;
                if (fv9Var2 != null) {
                    fv9Var2.u();
                    cv9Var.w = null;
                }
                cv9Var.Y = false;
                ww9 ww9Var = (ww9) cv9Var.k.b;
                ww9Var.i.post(new gw9(ww9Var, (byte) 3));
                break;
            case 1:
                cv9Var.H();
                break;
            case 2:
                cv9Var.r();
                break;
            case 3:
                int x = cv9Var.x();
                if (x != cv9Var.D0 && (lv9Var = cv9Var.v) != null) {
                    cv9Var.D0 = x;
                    lv9Var.s0 = x;
                    Handler handler2 = lv9Var.u;
                    if (lv9Var.r0 && handler2 != null) {
                        handler2.post(new jh7((Object) lv9Var, x, (byte) 19));
                    }
                    cv9Var.j.b("display rotation applied: degrees=" + x);
                    break;
                }
                break;
            case 4:
                cv9Var.c0();
                break;
            case 5:
                cv9Var.d0 = true;
                Handler handler3 = cv9Var.n;
                if (handler3 != null) {
                    handler3.post(new su9(cv9Var, (byte) 6));
                    break;
                }
                break;
            case 6:
                cv9Var.W();
                break;
            case 7:
                fv9 fv9Var3 = cv9Var.x;
                if (cv9Var.U && !cv9Var.Y && fv9Var3 != null && cv9Var.w == fv9Var3) {
                    cv9Var.x = null;
                    cv9Var.N(new IllegalStateException("Timed out waiting for synchronized audio and video start"));
                    break;
                }
                break;
            case 8:
                if (cv9Var.U && !cv9Var.Y && !cv9Var.d0 && cv9Var.z != null) {
                    cv9Var.j.b("active camera first frame timeout: dualActive=" + cv9Var.m0 + ", captureFrames=" + cv9Var.Z0 + ", retried=" + cv9Var.e0 + ", segmentElapsedMs=" + cv9.y(cv9Var.E0));
                    if (!cv9Var.e0) {
                        cv9Var.e0 = true;
                        if (!cv9Var.m0) {
                            cv9Var.j("active camera delivered no frames", null);
                            break;
                        } else {
                            cv9Var.z("active camera delivered no frames", null, false);
                            break;
                        }
                    }
                }
                break;
            default:
                if (cv9Var.m0 && cv9Var.M > 0.0f) {
                    if (cv9Var.U && !cv9Var.V && cv9Var.z != null && cv9Var.n0) {
                        cv9Var.w("zoom requested", null, 5);
                        break;
                    }
                } else {
                    cv9Var.a();
                    break;
                }
                break;
        }
    }
}
