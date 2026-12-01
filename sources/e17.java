// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final /* synthetic */ class e17 implements s17 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t17 b;
    public final /* synthetic */ long c;

    public /* synthetic */ e17(t17 t17Var, long j, byte b) {
        this.a = b;
        this.b = t17Var;
        this.c = j;
    }

    @Override // s17
    public final void a(a07 a07Var) {
        byte b = this.a;
        long j = this.c;
        t17 t17Var = this.b;
        switch (b) {
            case 0:
                b17 b17Var = t17Var.j;
                b17Var.t();
                b17Var.t.W((int) j);
                break;
            default:
                b17 b17Var2 = t17Var.j;
                b17Var2.t();
                b17Var2.t.d(j);
                break;
        }
    }
}
