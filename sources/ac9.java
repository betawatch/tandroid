// default package

import android.app.Activity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class ac9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ku1 b;
    public final /* synthetic */ Activity c;
    public final /* synthetic */ ave d;
    public final /* synthetic */ n57 e;

    public /* synthetic */ ac9(ku1 ku1Var, Activity activity, ave aveVar, n57 n57Var, byte b) {
        this.a = b;
        this.b = ku1Var;
        this.c = activity;
        this.d = aveVar;
        this.e = n57Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        n57 n57Var = this.e;
        ave aveVar = this.d;
        Activity activity = this.c;
        ku1 ku1Var = this.b;
        byte b2 = 2;
        switch (b) {
            case 0:
                d41.b0(ku1Var).c(pm.S2(md6.M0(2131754480, null), -1, 2, new p9(activity, (byte) 3), aveVar)).j();
                ku1Var.lb(n57Var);
                ku1Var.nb(n57Var);
                break;
            case 1:
                d41.b0(ku1Var).c(pm.S2(md6.M0(2131754480, null), -1, 2, new p9(activity, b2), aveVar)).j();
                ku1Var.lb(n57Var);
                ku1Var.nb(n57Var);
                break;
            default:
                d41.b0(ku1Var).c(pm.S2(md6.M0(2131754480, null), -1, 2, new p9(activity, (byte) 4), aveVar)).j();
                ku1Var.lb(n57Var);
                ku1Var.nb(n57Var);
                break;
        }
    }
}
