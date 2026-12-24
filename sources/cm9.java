// default package

import android.app.Activity;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final /* synthetic */ class cm9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zv1 b;
    public final /* synthetic */ Activity c;
    public final /* synthetic */ k0c d;
    public final /* synthetic */ fc7 e;

    public /* synthetic */ cm9(zv1 zv1Var, Activity activity, k0c k0cVar, fc7 fc7Var, byte b) {
        this.a = b;
        this.b = zv1Var;
        this.c = activity;
        this.d = k0cVar;
        this.e = fc7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fc7 fc7Var = this.e;
        k0c k0cVar = this.d;
        Activity activity = this.c;
        zv1 zv1Var = this.b;
        byte b2 = 2;
        switch (b) {
            case 0:
                j41.b0(zv1Var).c(bm.R2(wi6.M0(2131754480, null), -1, 2, new p9(activity, (byte) 3), k0cVar)).j();
                zv1Var.Za(fc7Var);
                zv1Var.bb(fc7Var);
                break;
            case 1:
                j41.b0(zv1Var).c(bm.R2(wi6.M0(2131754480, null), -1, 2, new p9(activity, b2), k0cVar)).j();
                zv1Var.Za(fc7Var);
                zv1Var.bb(fc7Var);
                break;
            default:
                j41.b0(zv1Var).c(bm.R2(wi6.M0(2131754480, null), -1, 2, new p9(activity, (byte) 4), k0cVar)).j();
                zv1Var.Za(fc7Var);
                zv1Var.bb(fc7Var);
                break;
        }
    }
}
