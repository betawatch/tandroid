// default package

import android.app.Activity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mj9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yv1 b;
    public final /* synthetic */ Activity c;
    public final /* synthetic */ wie d;
    public final /* synthetic */ xa7 e;

    public /* synthetic */ mj9(yv1 yv1Var, Activity activity, wie wieVar, xa7 xa7Var, byte b) {
        this.a = b;
        this.b = yv1Var;
        this.c = activity;
        this.d = wieVar;
        this.e = xa7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xa7 xa7Var = this.e;
        wie wieVar = this.d;
        Activity activity = this.c;
        yv1 yv1Var = this.b;
        byte b2 = 2;
        switch (b) {
            case 0:
                u41.b0(yv1Var).c(nm.S2(ki6.M0(2131754480, null), -1, 2, new n9(activity, (byte) 3), wieVar)).j();
                yv1Var.lb(xa7Var);
                yv1Var.nb(xa7Var);
                break;
            case 1:
                u41.b0(yv1Var).c(nm.S2(ki6.M0(2131754480, null), -1, 2, new n9(activity, b2), wieVar)).j();
                yv1Var.lb(xa7Var);
                yv1Var.nb(xa7Var);
                break;
            default:
                u41.b0(yv1Var).c(nm.S2(ki6.M0(2131754480, null), -1, 2, new n9(activity, (byte) 4), wieVar)).j();
                yv1Var.lb(xa7Var);
                yv1Var.nb(xa7Var);
                break;
        }
    }
}
