// default package

import android.app.Activity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ng9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bw1 b;
    public final /* synthetic */ Activity c;
    public final /* synthetic */ rtb d;
    public final /* synthetic */ s87 e;

    public /* synthetic */ ng9(bw1 bw1Var, Activity activity, rtb rtbVar, s87 s87Var, byte b) {
        this.a = b;
        this.b = bw1Var;
        this.c = activity;
        this.d = rtbVar;
        this.e = s87Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        s87 s87Var = this.e;
        rtb rtbVar = this.d;
        Activity activity = this.c;
        bw1 bw1Var = this.b;
        byte b2 = 2;
        switch (b) {
            case 0:
                b41.b0(bw1Var).c(ol.O2(of6.M0(2131754480, null), -1, 2, new m9(activity, (byte) 3), rtbVar)).j();
                bw1Var.ab(s87Var);
                bw1Var.cb(s87Var);
                break;
            case 1:
                b41.b0(bw1Var).c(ol.O2(of6.M0(2131754480, null), -1, 2, new m9(activity, b2), rtbVar)).j();
                bw1Var.ab(s87Var);
                bw1Var.cb(s87Var);
                break;
            default:
                b41.b0(bw1Var).c(ol.O2(of6.M0(2131754480, null), -1, 2, new m9(activity, (byte) 4), rtbVar)).j();
                bw1Var.ab(s87Var);
                bw1Var.cb(s87Var);
                break;
        }
    }
}
