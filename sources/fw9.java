// default package

import android.os.Handler;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class fw9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mw9 b;
    public final /* synthetic */ pw9 c;

    public /* synthetic */ fw9(mw9 mw9Var, pw9 pw9Var, byte b) {
        this.a = b;
        this.b = mw9Var;
        this.c = pw9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        vw9 vw9Var;
        byte b = 2;
        switch (this.a) {
            case 0:
                mw9 mw9Var = this.b;
                pw9 pw9Var = this.c;
                mw9Var.getClass();
                fw9 fw9Var = new fw9(mw9Var, pw9Var, (byte) 3);
                Handler handler = mw9Var.n;
                if (handler != null) {
                    handler.post(fw9Var);
                    return;
                }
                return;
            case 1:
                mw9 mw9Var2 = this.b;
                pw9 pw9Var2 = this.c;
                mw9Var2.getClass();
                fw9 fw9Var2 = new fw9(mw9Var2, pw9Var2, b);
                Handler handler2 = mw9Var2.n;
                if (handler2 != null) {
                    handler2.post(fw9Var2);
                    return;
                }
                return;
            case 2:
                mw9 mw9Var3 = this.b;
                pw9 pw9Var3 = this.c;
                if (mw9Var3.U && !mw9Var3.Y && mw9Var3.w == pw9Var3) {
                    mw9Var3.f();
                    if (mw9Var3.h0 == 0) {
                        mw9Var3.h0 = pw9Var3.e;
                    }
                    mw9Var3.j.b("common A/V start completed: segmentElapsedMs=" + mw9.y(mw9Var3.E0));
                    fy9 fy9Var = (fy9) mw9Var3.k.b;
                    fy9Var.i.post(new qx9(fy9Var, b));
                    return;
                }
                return;
            default:
                mw9 mw9Var4 = this.b;
                pw9 pw9Var4 = this.c;
                if (!mw9Var4.U || mw9Var4.Y || mw9Var4.w != pw9Var4 || mw9Var4.z == null || (vw9Var = mw9Var4.v) == null) {
                    return;
                }
                try {
                    long j = pw9Var4.F;
                    if (j <= 0) {
                        throw new IllegalArgumentException("Invalid recording time origin");
                    }
                    vw9Var.p = j;
                    vw9Var.Q = -1L;
                    vw9Var.R = 0L;
                    vw9Var.S = -1L;
                    vw9Var.q = Long.MAX_VALUE;
                    vw9Var.t0 = true;
                    mw9Var4.j.b("common A/V start armed; waiting for next camera frame: segmentElapsedMs=" + mw9.y(mw9Var4.E0));
                    return;
                } catch (RuntimeException e) {
                    mw9Var4.f();
                    mw9Var4.N(e);
                    return;
                }
        }
    }
}
