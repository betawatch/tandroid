// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class s58 implements md {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x58 b;

    public /* synthetic */ s58(x58 x58Var, byte b) {
        this.a = b;
        this.b = x58Var;
    }

    @Override // md
    public final void n(pd pdVar, int i) {
        byte b = this.a;
        x58 x58Var = this.b;
        switch (b) {
            case 0:
                x58Var.c(true);
                x58Var.R.N1(null, 0, true);
                break;
            default:
                x58Var.c(true);
                x58Var.R.finishFragment();
                break;
        }
    }
}
