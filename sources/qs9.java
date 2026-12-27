// default package

import android.app.Activity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class qs9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rx1 b;
    public final /* synthetic */ Activity c;
    public final /* synthetic */ krd d;
    public final /* synthetic */ vh7 e;

    public /* synthetic */ qs9(rx1 rx1Var, Activity activity, krd krdVar, vh7 vh7Var, byte b) {
        this.a = b;
        this.b = rx1Var;
        this.c = activity;
        this.d = krdVar;
        this.e = vh7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vh7 vh7Var = this.e;
        krd krdVar = this.d;
        Activity activity = this.c;
        rx1 rx1Var = this.b;
        byte b2 = 2;
        switch (b) {
            case 0:
                x51.b0(rx1Var).c(an.S2(qo6.M0(2131754480, null), -1, 2, new p9(activity, (byte) 3), krdVar)).j();
                rx1Var.lb(vh7Var);
                rx1Var.nb(vh7Var);
                break;
            case 1:
                x51.b0(rx1Var).c(an.S2(qo6.M0(2131754480, null), -1, 2, new p9(activity, b2), krdVar)).j();
                rx1Var.lb(vh7Var);
                rx1Var.nb(vh7Var);
                break;
            default:
                x51.b0(rx1Var).c(an.S2(qo6.M0(2131754480, null), -1, 2, new p9(activity, (byte) 4), krdVar)).j();
                rx1Var.lb(vh7Var);
                rx1Var.nb(vh7Var);
                break;
        }
    }
}
