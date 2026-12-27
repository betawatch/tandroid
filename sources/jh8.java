// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jh8 implements ve {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nh8 b;

    public /* synthetic */ jh8(nh8 nh8Var, byte b) {
        this.a = b;
        this.b = nh8Var;
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        byte b = this.a;
        nh8 nh8Var = this.b;
        switch (b) {
            case 0:
                nh8Var.c(true);
                nh8Var.U.V1(null, 0, true);
                break;
            default:
                nh8Var.c(true);
                nh8Var.U.finishFragment();
                break;
        }
    }
}
