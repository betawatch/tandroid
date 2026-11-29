// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class o74 implements z96, l17 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ o74(int i, ni8 ni8Var, ni8 ni8Var2) {
        this.a = i;
        this.b = ni8Var;
        this.c = ni8Var2;
    }

    @Override // l17
    public final void a(uy6 uy6Var, int i) {
        ((p17) this.b).S(uy6Var, i, this.a, (m17) this.c);
    }

    @Override // z96
    public final void invoke(Object obj) {
        ni8 ni8Var = (ni8) this.b;
        ni8 ni8Var2 = (ni8) this.c;
        mi8 mi8Var = (mi8) obj;
        byte b = this.a;
        mi8Var.f(b);
        mi8Var.A(b, ni8Var, ni8Var2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ o74(p17 p17Var, int i, m17 m17Var) {
        this.b = p17Var;
        this.a = i;
        this.c = m17Var;
    }
}
