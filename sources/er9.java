// default package

import android.app.Activity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class er9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zw1 b;
    public final /* synthetic */ Activity c;
    public final /* synthetic */ f6c d;
    public final /* synthetic */ ug7 e;

    public /* synthetic */ er9(zw1 zw1Var, Activity activity, f6c f6cVar, ug7 ug7Var, byte b) {
        this.a = b;
        this.b = zw1Var;
        this.c = activity;
        this.d = f6cVar;
        this.e = ug7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ug7 ug7Var = this.e;
        f6c f6cVar = this.d;
        Activity activity = this.c;
        zw1 zw1Var = this.b;
        byte b2 = 2;
        switch (b) {
            case 0:
                d51.b0(zw1Var).c(cm.Q2(on6.M0(2131754480, null), -1, 2, new p9(activity, (byte) 3), f6cVar)).j();
                zw1Var.eb(ug7Var);
                zw1Var.gb(ug7Var);
                break;
            case 1:
                d51.b0(zw1Var).c(cm.Q2(on6.M0(2131754480, null), -1, 2, new p9(activity, b2), f6cVar)).j();
                zw1Var.eb(ug7Var);
                zw1Var.gb(ug7Var);
                break;
            default:
                d51.b0(zw1Var).c(cm.Q2(on6.M0(2131754480, null), -1, 2, new p9(activity, (byte) 4), f6cVar)).j();
                zw1Var.eb(ug7Var);
                zw1Var.gb(ug7Var);
                break;
        }
    }
}
