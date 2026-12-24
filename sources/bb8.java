// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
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
