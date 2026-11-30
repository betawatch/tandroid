// default package

import android.app.Activity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ue9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cv1 b;
    public final /* synthetic */ Activity c;
    public final /* synthetic */ trb d;
    public final /* synthetic */ a77 e;

    public /* synthetic */ ue9(cv1 cv1Var, Activity activity, trb trbVar, a77 a77Var, byte b) {
        this.a = b;
        this.b = cv1Var;
        this.c = activity;
        this.d = trbVar;
        this.e = a77Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        a77 a77Var = this.e;
        trb trbVar = this.d;
        Activity activity = this.c;
        cv1 cv1Var = this.b;
        byte b2 = 2;
        switch (b) {
            case 0:
                e31.b0(cv1Var).c(hl.O2(xd6.M0(2131754480, null), -1, 2, new m9(activity, (byte) 3), trbVar)).j();
                cv1Var.Za(a77Var);
                cv1Var.bb(a77Var);
                break;
            case 1:
                e31.b0(cv1Var).c(hl.O2(xd6.M0(2131754480, null), -1, 2, new m9(activity, b2), trbVar)).j();
                cv1Var.Za(a77Var);
                cv1Var.bb(a77Var);
                break;
            default:
                e31.b0(cv1Var).c(hl.O2(xd6.M0(2131754480, null), -1, 2, new m9(activity, (byte) 4), trbVar)).j();
                cv1Var.Za(a77Var);
                cv1Var.bb(a77Var);
                break;
        }
    }
}
