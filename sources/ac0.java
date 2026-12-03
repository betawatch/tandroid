// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class ac0 extends d6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lc0 b;

    public /* synthetic */ ac0(lc0 lc0Var, byte b) {
        this.a = b;
        this.b = lc0Var;
    }

    @Override // d6
    public final void b(int i) {
        byte b = this.a;
        lc0 lc0Var = this.b;
        switch (b) {
            case 0:
                if (i == -1) {
                    lc0Var.i0();
                    break;
                }
                break;
            default:
                if (i == -1) {
                    lc0Var.i0();
                }
                if (i == 1) {
                    lc0Var.k0();
                    break;
                }
                break;
        }
    }
}
