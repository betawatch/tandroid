// default package

import android.os.Handler;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class fw9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pw9 b;

    public /* synthetic */ fw9(pw9 pw9Var, byte b) {
        this.a = b;
        this.b = pw9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        yw9 yw9Var;
        byte b = this.a;
        pw9 pw9Var = this.b;
        switch (b) {
            case 0:
                pw9Var.U = false;
                pw9Var.f();
                sw9 sw9Var = pw9Var.w;
                if (sw9Var != null) {
                    long p = sw9Var.p();
                    yw9 yw9Var2 = pw9Var.v;
                    if (yw9Var2 != null && p != Long.MAX_VALUE) {
                        yw9Var2.q = Math.max(0L, p) * 1000;
                        Handler handler = yw9Var2.u;
                        if (handler != null) {
                            handler.removeCallbacks(yw9Var2.y0);
                        }
                    }
                }
                pw9Var.k();
                sw9 sw9Var2 = pw9Var.w;
                if (sw9Var2 != null) {
                    sw9Var2.u();
                    pw9Var.w = null;
                }
                pw9Var.Y = false;
                iy9 iy9Var = (iy9) pw9Var.k.b;
                iy9Var.i.post(new tx9(iy9Var, (byte) 3));
                break;
            case 1:
                pw9Var.H();
                break;
            case 2:
                pw9Var.r();
                break;
            case 3:
                int x = pw9Var.x();
                if (x != pw9Var.D0 && (yw9Var = pw9Var.v) != null) {
                    pw9Var.D0 = x;
                    yw9Var.s0 = x;
                    Handler handler2 = yw9Var.u;
                    if (yw9Var.r0 && handler2 != null) {
                        handler2.post(new mi7((Object) yw9Var, x, (byte) 19));
                    }
                    pw9Var.j.b("display rotation applied: degrees=" + x);
                    break;
                }
                break;
            case 4:
                pw9Var.c0();
                break;
            case 5:
                pw9Var.d0 = true;
                Handler handler3 = pw9Var.n;
                if (handler3 != null) {
                    handler3.post(new fw9(pw9Var, (byte) 6));
                    break;
                }
                break;
            case 6:
                pw9Var.W();
                break;
            case 7:
                sw9 sw9Var3 = pw9Var.x;
                if (pw9Var.U && !pw9Var.Y && sw9Var3 != null && pw9Var.w == sw9Var3) {
                    pw9Var.x = null;
                    pw9Var.N(new IllegalStateException("Timed out waiting for synchronized audio and video start"));
                    break;
                }
                break;
            case 8:
                if (pw9Var.U && !pw9Var.Y && !pw9Var.d0 && pw9Var.z != null) {
                    pw9Var.j.b("active camera first frame timeout: dualActive=" + pw9Var.m0 + ", captureFrames=" + pw9Var.Z0 + ", retried=" + pw9Var.e0 + ", segmentElapsedMs=" + pw9.y(pw9Var.E0));
                    if (!pw9Var.e0) {
                        pw9Var.e0 = true;
                        if (!pw9Var.m0) {
                            pw9Var.j("active camera delivered no frames", null);
                            break;
                        } else {
                            pw9Var.z("active camera delivered no frames", null, false);
                            break;
                        }
                    }
                }
                break;
            default:
                if (pw9Var.m0 && pw9Var.M > 0.0f) {
                    if (pw9Var.U && !pw9Var.V && pw9Var.z != null && pw9Var.n0) {
                        pw9Var.w("zoom requested", null, 5);
                        break;
                    }
                } else {
                    pw9Var.a();
                    break;
                }
                break;
        }
    }
}
