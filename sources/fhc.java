// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final /* synthetic */ class fhc implements g66, f66 {
    public final /* synthetic */ bic a;
    public final /* synthetic */ fc7 b;
    public final /* synthetic */ b31 c;
    public final /* synthetic */ ir2 d;

    public /* synthetic */ fhc(bic bicVar, fc7 fc7Var, b31 b31Var, ir2 ir2Var) {
        this.a = bicVar;
        this.b = fc7Var;
        this.c = b31Var;
        this.d = ir2Var;
    }

    @Override // g66
    public final void a(String str) {
        bm.g3(new y7b(this.a, this.b, str, this.c, this.d, (byte) 11));
    }

    @Override // f66
    public final void l(Exception exc) {
        bm.g3(new x3b((Object) this.a, (Object) this.b, (Object) this.c, (Object) this.d, (byte) 18));
    }
}
