// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class or6 implements ve {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xu6 b;

    public /* synthetic */ or6(xu6 xu6Var, byte b) {
        this.a = b;
        this.b = xu6Var;
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        byte b = this.a;
        xu6 xu6Var = this.b;
        switch (b) {
            case 0:
                xu6Var.b[xu6Var.a].d();
                xu6Var.O1(true, true);
                break;
            default:
                xu6Var.r0 = true;
                if (xu6Var.a != 0) {
                    xu6Var.a2(0, true, null, true);
                    break;
                }
                break;
        }
    }
}
