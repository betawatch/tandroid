// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bb8 implements vd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fb8 b;

    public /* synthetic */ bb8(fb8 fb8Var, byte b) {
        this.a = b;
        this.b = fb8Var;
    }

    @Override // vd
    public final void u(de deVar, int i) {
        byte b = this.a;
        fb8 fb8Var = this.b;
        switch (b) {
            case 0:
                fb8Var.c(true);
                fb8Var.R.O1(null, 0, true);
                break;
            default:
                fb8Var.c(true);
                fb8Var.R.finishFragment();
                break;
        }
    }
}
