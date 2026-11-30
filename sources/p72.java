// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class p72 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nu3 b;

    public /* synthetic */ p72(nu3 nu3Var, byte b) {
        this.a = b;
        this.b = nu3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        nu3 nu3Var = this.b;
        switch (b) {
            case 0:
                mu3 mu3Var = nu3Var.d;
                mu3Var.requestFocus();
                hl.F3(mu3Var);
                break;
            default:
                hl.u1(nu3Var.d);
                break;
        }
    }
}
