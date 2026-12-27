// default package

import android.app.Activity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class rr9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qx1 b;
    public final /* synthetic */ Activity c;
    public final /* synthetic */ bqd d;
    public final /* synthetic */ hh7 e;

    public /* synthetic */ rr9(qx1 qx1Var, Activity activity, bqd bqdVar, hh7 hh7Var, byte b) {
        this.a = b;
        this.b = qx1Var;
        this.c = activity;
        this.d = bqdVar;
        this.e = hh7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hh7 hh7Var = this.e;
        bqd bqdVar = this.d;
        Activity activity = this.c;
        qx1 qx1Var = this.b;
        byte b2 = 2;
        switch (b) {
            case 0:
                w51.b0(qx1Var).c(an.S2(oo6.M0(2131754480, null), -1, 2, new p9(activity, (byte) 3), bqdVar)).j();
                qx1Var.lb(hh7Var);
                qx1Var.nb(hh7Var);
                break;
            case 1:
                w51.b0(qx1Var).c(an.S2(oo6.M0(2131754480, null), -1, 2, new p9(activity, b2), bqdVar)).j();
                qx1Var.lb(hh7Var);
                qx1Var.nb(hh7Var);
                break;
            default:
                w51.b0(qx1Var).c(an.S2(oo6.M0(2131754480, null), -1, 2, new p9(activity, (byte) 4), bqdVar)).j();
                qx1Var.lb(hh7Var);
                qx1Var.nb(hh7Var);
                break;
        }
    }
}
