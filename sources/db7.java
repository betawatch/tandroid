// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class db7 implements rb7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sb7 b;
    public final /* synthetic */ long c;

    public /* synthetic */ db7(sb7 sb7Var, long j, byte b) {
        this.a = b;
        this.b = sb7Var;
        this.c = j;
    }

    @Override // rb7
    public final void a(z97 z97Var) {
        byte b = this.a;
        long j = this.c;
        sb7 sb7Var = this.b;
        switch (b) {
            case 0:
                ab7 ab7Var = sb7Var.j;
                ab7Var.t();
                ab7Var.t.W((int) j);
                break;
            default:
                ab7 ab7Var2 = sb7Var.j;
                ab7Var2.t();
                ab7Var2.t.c(j);
                break;
        }
    }
}
