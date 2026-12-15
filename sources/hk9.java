// default package

import android.app.Activity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hk9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gw1 b;
    public final /* synthetic */ Activity c;
    public final /* synthetic */ cyb d;
    public final /* synthetic */ db7 e;

    public /* synthetic */ hk9(gw1 gw1Var, Activity activity, cyb cybVar, db7 db7Var, byte b) {
        this.a = b;
        this.b = gw1Var;
        this.c = activity;
        this.d = cybVar;
        this.e = db7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        db7 db7Var = this.e;
        cyb cybVar = this.d;
        Activity activity = this.c;
        gw1 gw1Var = this.b;
        byte b2 = 2;
        switch (b) {
            case 0:
                m41.b0(gw1Var).c(bm.Q2(ki6.M0(2131754480, null), -1, 2, new p9(activity, (byte) 3), cybVar)).j();
                gw1Var.Xa(db7Var);
                gw1Var.Za(db7Var);
                break;
            case 1:
                m41.b0(gw1Var).c(bm.Q2(ki6.M0(2131754480, null), -1, 2, new p9(activity, b2), cybVar)).j();
                gw1Var.Xa(db7Var);
                gw1Var.Za(db7Var);
                break;
            default:
                m41.b0(gw1Var).c(bm.Q2(ki6.M0(2131754480, null), -1, 2, new p9(activity, (byte) 4), cybVar)).j();
                gw1Var.Xa(db7Var);
                gw1Var.Za(db7Var);
                break;
        }
    }
}
