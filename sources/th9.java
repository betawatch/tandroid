// default package

import android.app.Activity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class th9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bw1 b;
    public final /* synthetic */ Activity c;
    public final /* synthetic */ hvb d;
    public final /* synthetic */ e97 e;

    public /* synthetic */ th9(bw1 bw1Var, Activity activity, hvb hvbVar, e97 e97Var, byte b) {
        this.a = b;
        this.b = bw1Var;
        this.c = activity;
        this.d = hvbVar;
        this.e = e97Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        e97 e97Var = this.e;
        hvb hvbVar = this.d;
        Activity activity = this.c;
        bw1 bw1Var = this.b;
        byte b2 = 2;
        switch (b) {
            case 0:
                c41.b0(bw1Var).c(pl.P2(ag6.M0(2131754480, null), -1, 2, new n9(activity, (byte) 3), hvbVar)).j();
                bw1Var.ab(e97Var);
                bw1Var.cb(e97Var);
                break;
            case 1:
                c41.b0(bw1Var).c(pl.P2(ag6.M0(2131754480, null), -1, 2, new n9(activity, b2), hvbVar)).j();
                bw1Var.ab(e97Var);
                bw1Var.cb(e97Var);
                break;
            default:
                c41.b0(bw1Var).c(pl.P2(ag6.M0(2131754480, null), -1, 2, new n9(activity, (byte) 4), hvbVar)).j();
                bw1Var.ab(e97Var);
                bw1Var.cb(e97Var);
                break;
        }
    }
}
