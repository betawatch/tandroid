// default package

import android.app.Activity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fk9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gw1 b;
    public final /* synthetic */ Activity c;
    public final /* synthetic */ ayb d;
    public final /* synthetic */ bb7 e;

    public /* synthetic */ fk9(gw1 gw1Var, Activity activity, ayb aybVar, bb7 bb7Var, byte b) {
        this.a = b;
        this.b = gw1Var;
        this.c = activity;
        this.d = aybVar;
        this.e = bb7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bb7 bb7Var = this.e;
        ayb aybVar = this.d;
        Activity activity = this.c;
        gw1 gw1Var = this.b;
        byte b2 = 2;
        switch (b) {
            case 0:
                m41.b0(gw1Var).c(bm.Q2(ii6.M0(2131754480, null), -1, 2, new p9(activity, (byte) 3), aybVar)).j();
                gw1Var.Xa(bb7Var);
                gw1Var.Za(bb7Var);
                break;
            case 1:
                m41.b0(gw1Var).c(bm.Q2(ii6.M0(2131754480, null), -1, 2, new p9(activity, b2), aybVar)).j();
                gw1Var.Xa(bb7Var);
                gw1Var.Za(bb7Var);
                break;
            default:
                m41.b0(gw1Var).c(bm.Q2(ii6.M0(2131754480, null), -1, 2, new p9(activity, (byte) 4), aybVar)).j();
                gw1Var.Xa(bb7Var);
                gw1Var.Za(bb7Var);
                break;
        }
    }
}
