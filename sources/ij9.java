// default package

import android.app.Activity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class ij9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kw1 b;
    public final /* synthetic */ Activity c;
    public final /* synthetic */ iwb d;
    public final /* synthetic */ pa7 e;

    public /* synthetic */ ij9(kw1 kw1Var, Activity activity, iwb iwbVar, pa7 pa7Var, byte b) {
        this.a = b;
        this.b = kw1Var;
        this.c = activity;
        this.d = iwbVar;
        this.e = pa7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pa7 pa7Var = this.e;
        iwb iwbVar = this.d;
        Activity activity = this.c;
        kw1 kw1Var = this.b;
        byte b2 = 2;
        switch (b) {
            case 0:
                m41.b0(kw1Var).c(bm.Q2(kh6.M0(2131754480, null), -1, 2, new o9(activity, (byte) 3), iwbVar)).j();
                kw1Var.ab(pa7Var);
                kw1Var.cb(pa7Var);
                break;
            case 1:
                m41.b0(kw1Var).c(bm.Q2(kh6.M0(2131754480, null), -1, 2, new o9(activity, b2), iwbVar)).j();
                kw1Var.ab(pa7Var);
                kw1Var.cb(pa7Var);
                break;
            default:
                m41.b0(kw1Var).c(bm.Q2(kh6.M0(2131754480, null), -1, 2, new o9(activity, (byte) 4), iwbVar)).j();
                kw1Var.ab(pa7Var);
                kw1Var.cb(pa7Var);
                break;
        }
    }
}
