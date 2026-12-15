// default package

import android.os.Handler;
import j$.util.Objects;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class dw9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mw9 b;
    public final /* synthetic */ yx9 c;
    public final /* synthetic */ long d;

    public /* synthetic */ dw9(mw9 mw9Var, yx9 yx9Var, long j, byte b) {
        this.a = b;
        this.b = mw9Var;
        this.c = yx9Var;
        this.d = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                mw9 mw9Var = this.b;
                mw9Var.c.post(new dw9(mw9Var, this.c, this.d, (byte) 1));
                break;
            default:
                mw9 mw9Var2 = this.b;
                yx9 yx9Var = this.c;
                long j = this.d;
                if (mw9Var2.U && mw9Var2.F == yx9Var) {
                    mw9Var2.j.b("camera switch first preview frame: path=DUAL_ACTIVE, totalElapsedMs=" + mw9.y(j));
                    fy9 fy9Var = (fy9) mw9Var2.k.b;
                    Handler handler = fy9Var.i;
                    wl4 wl4Var = fy9Var.d;
                    Objects.requireNonNull(wl4Var);
                    handler.post(new iv9(wl4Var, (byte) 3));
                    break;
                }
                break;
        }
    }
}
