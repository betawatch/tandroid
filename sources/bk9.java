// default package

import android.app.Activity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bk9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gw1 b;
    public final /* synthetic */ Activity c;
    public final /* synthetic */ rxb d;
    public final /* synthetic */ xa7 e;

    public /* synthetic */ bk9(gw1 gw1Var, Activity activity, rxb rxbVar, xa7 xa7Var, byte b) {
        this.a = b;
        this.b = gw1Var;
        this.c = activity;
        this.d = rxbVar;
        this.e = xa7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xa7 xa7Var = this.e;
        rxb rxbVar = this.d;
        Activity activity = this.c;
        gw1 gw1Var = this.b;
        byte b2 = 2;
        switch (b) {
            case 0:
                m41.b0(gw1Var).c(bm.Q2(fi6.M0(2131754480, null), -1, 2, new p9(activity, (byte) 3), rxbVar)).j();
                gw1Var.Xa(xa7Var);
                gw1Var.Za(xa7Var);
                break;
            case 1:
                m41.b0(gw1Var).c(bm.Q2(fi6.M0(2131754480, null), -1, 2, new p9(activity, b2), rxbVar)).j();
                gw1Var.Xa(xa7Var);
                gw1Var.Za(xa7Var);
                break;
            default:
                m41.b0(gw1Var).c(bm.Q2(fi6.M0(2131754480, null), -1, 2, new p9(activity, (byte) 4), rxbVar)).j();
                gw1Var.Xa(xa7Var);
                gw1Var.Za(xa7Var);
                break;
        }
    }
}
