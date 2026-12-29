// default package

import android.app.Activity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class el9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yv1 b;
    public final /* synthetic */ Activity c;
    public final /* synthetic */ ule d;
    public final /* synthetic */ dc7 e;

    public /* synthetic */ el9(yv1 yv1Var, Activity activity, ule uleVar, dc7 dc7Var, byte b) {
        this.a = b;
        this.b = yv1Var;
        this.c = activity;
        this.d = uleVar;
        this.e = dc7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        dc7 dc7Var = this.e;
        ule uleVar = this.d;
        Activity activity = this.c;
        yv1 yv1Var = this.b;
        byte b2 = 2;
        switch (b) {
            case 0:
                v41.b0(yv1Var).c(nm.S2(fj6.M0(2131754480, null), -1, 2, new n9(activity, (byte) 3), uleVar)).j();
                yv1Var.lb(dc7Var);
                yv1Var.nb(dc7Var);
                break;
            case 1:
                v41.b0(yv1Var).c(nm.S2(fj6.M0(2131754480, null), -1, 2, new n9(activity, b2), uleVar)).j();
                yv1Var.lb(dc7Var);
                yv1Var.nb(dc7Var);
                break;
            default:
                v41.b0(yv1Var).c(nm.S2(fj6.M0(2131754480, null), -1, 2, new n9(activity, (byte) 4), uleVar)).j();
                yv1Var.lb(dc7Var);
                yv1Var.nb(dc7Var);
                break;
        }
    }
}
