// default package

import android.app.Activity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ek9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gw1 b;
    public final /* synthetic */ Activity c;
    public final /* synthetic */ yxb d;
    public final /* synthetic */ ab7 e;

    public /* synthetic */ ek9(gw1 gw1Var, Activity activity, yxb yxbVar, ab7 ab7Var, byte b) {
        this.a = b;
        this.b = gw1Var;
        this.c = activity;
        this.d = yxbVar;
        this.e = ab7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ab7 ab7Var = this.e;
        yxb yxbVar = this.d;
        Activity activity = this.c;
        gw1 gw1Var = this.b;
        byte b2 = 2;
        switch (b) {
            case 0:
                m41.b0(gw1Var).c(bm.Q2(hi6.M0(2131754480, null), -1, 2, new p9(activity, (byte) 3), yxbVar)).j();
                gw1Var.Xa(ab7Var);
                gw1Var.Za(ab7Var);
                break;
            case 1:
                m41.b0(gw1Var).c(bm.Q2(hi6.M0(2131754480, null), -1, 2, new p9(activity, b2), yxbVar)).j();
                gw1Var.Xa(ab7Var);
                gw1Var.Za(ab7Var);
                break;
            default:
                m41.b0(gw1Var).c(bm.Q2(hi6.M0(2131754480, null), -1, 2, new p9(activity, (byte) 4), yxbVar)).j();
                gw1Var.Xa(ab7Var);
                gw1Var.Za(ab7Var);
                break;
        }
    }
}
