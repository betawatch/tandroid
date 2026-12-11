// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class us8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bt8 b;

    public /* synthetic */ us8(bt8 bt8Var, byte b) {
        this.a = b;
        this.b = bt8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bt8 bt8Var = this.b;
        switch (b) {
            case 0:
                v11.u(bt8Var.getContext(), "https://" + li7.s1(bt8Var.P1).P2 + "/nft/" + bt8Var.u2.slug);
                break;
            case 1:
                try {
                    bt8Var.c.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                bt8Var.f2.c(bt8Var.B2);
                break;
            default:
                bt8Var.F2[0].setVisibility(8);
                break;
        }
    }
}
