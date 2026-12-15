// default package

import android.os.Handler;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class cw9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mw9 b;

    public /* synthetic */ cw9(mw9 mw9Var, byte b) {
        this.a = b;
        this.b = mw9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        vw9 vw9Var;
        byte b = this.a;
        mw9 mw9Var = this.b;
        switch (b) {
            case 0:
                mw9Var.U = false;
                mw9Var.f();
                pw9 pw9Var = mw9Var.w;
                if (pw9Var != null) {
                    long p = pw9Var.p();
                    vw9 vw9Var2 = mw9Var.v;
                    if (vw9Var2 != null && p != Long.MAX_VALUE) {
                        vw9Var2.q = Math.max(0L, p) * 1000;
                        Handler handler = vw9Var2.u;
                        if (handler != null) {
                            handler.removeCallbacks(vw9Var2.y0);
                        }
                    }
                }
                mw9Var.k();
                pw9 pw9Var2 = mw9Var.w;
                if (pw9Var2 != null) {
                    pw9Var2.u();
                    mw9Var.w = null;
                }
                mw9Var.Y = false;
                fy9 fy9Var = (fy9) mw9Var.k.b;
                fy9Var.i.post(new qx9(fy9Var, (byte) 3));
                break;
            case 1:
                mw9Var.H();
                break;
            case 2:
                mw9Var.r();
                break;
            case 3:
                int x = mw9Var.x();
                if (x != mw9Var.D0 && (vw9Var = mw9Var.v) != null) {
                    mw9Var.D0 = x;
                    vw9Var.s0 = x;
                    Handler handler2 = vw9Var.u;
                    if (vw9Var.r0 && handler2 != null) {
                        handler2.post(new ji7((Object) vw9Var, x, (byte) 19));
                    }
                    mw9Var.j.b("display rotation applied: degrees=" + x);
                    break;
                }
                break;
            case 4:
                mw9Var.c0();
                break;
            case 5:
                mw9Var.d0 = true;
                Handler handler3 = mw9Var.n;
                if (handler3 != null) {
                    handler3.post(new cw9(mw9Var, (byte) 6));
                    break;
                }
                break;
            case 6:
                mw9Var.W();
                break;
            case 7:
                pw9 pw9Var3 = mw9Var.x;
                if (mw9Var.U && !mw9Var.Y && pw9Var3 != null && mw9Var.w == pw9Var3) {
                    mw9Var.x = null;
                    mw9Var.N(new IllegalStateException("Timed out waiting for synchronized audio and video start"));
                    break;
                }
                break;
            case 8:
                if (mw9Var.U && !mw9Var.Y && !mw9Var.d0 && mw9Var.z != null) {
                    mw9Var.j.b("active camera first frame timeout: dualActive=" + mw9Var.m0 + ", captureFrames=" + mw9Var.Z0 + ", retried=" + mw9Var.e0 + ", segmentElapsedMs=" + mw9.y(mw9Var.E0));
                    if (!mw9Var.e0) {
                        mw9Var.e0 = true;
                        if (!mw9Var.m0) {
                            mw9Var.j("active camera delivered no frames", null);
                            break;
                        } else {
                            mw9Var.z("active camera delivered no frames", null, false);
                            break;
                        }
                    }
                }
                break;
            default:
                if (mw9Var.m0 && mw9Var.M > 0.0f) {
                    if (mw9Var.U && !mw9Var.V && mw9Var.z != null && mw9Var.n0) {
                        mw9Var.w("zoom requested", null, 5);
                        break;
                    }
                } else {
                    mw9Var.a();
                    break;
                }
                break;
        }
    }
}
