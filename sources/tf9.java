// default package

import android.app.Activity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class tf9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wu1 b;
    public final /* synthetic */ Activity c;
    public final /* synthetic */ wue d;
    public final /* synthetic */ z77 e;

    public /* synthetic */ tf9(wu1 wu1Var, Activity activity, wue wueVar, z77 z77Var, byte b) {
        this.a = b;
        this.b = wu1Var;
        this.c = activity;
        this.d = wueVar;
        this.e = z77Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        z77 z77Var = this.e;
        wue wueVar = this.d;
        Activity activity = this.c;
        wu1 wu1Var = this.b;
        byte b2 = 2;
        switch (b) {
            case 0:
                j41.b0(wu1Var).c(pm.S2(rf6.M0(2131754480, null), -1, 2, new p9(activity, (byte) 3), wueVar)).j();
                wu1Var.lb(z77Var);
                wu1Var.nb(z77Var);
                break;
            case 1:
                j41.b0(wu1Var).c(pm.S2(rf6.M0(2131754480, null), -1, 2, new p9(activity, b2), wueVar)).j();
                wu1Var.lb(z77Var);
                wu1Var.nb(z77Var);
                break;
            default:
                j41.b0(wu1Var).c(pm.S2(rf6.M0(2131754480, null), -1, 2, new p9(activity, (byte) 4), wueVar)).j();
                wu1Var.lb(z77Var);
                wu1Var.nb(z77Var);
                break;
        }
    }
}
