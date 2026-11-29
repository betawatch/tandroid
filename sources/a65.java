// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class a65 implements rfc {
    public final /* synthetic */ o65 a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ c61 c;
    public final /* synthetic */ c61 d;
    public final /* synthetic */ s65 e;
    public final /* synthetic */ ym7 f;
    public final /* synthetic */ boolean[] g;
    public final /* synthetic */ wqb h;

    public /* synthetic */ a65(o65 o65Var, boolean[] zArr, c61 c61Var, c61 c61Var2, s65 s65Var, ym7 ym7Var, boolean[] zArr2, wqb wqbVar) {
        this.a = o65Var;
        this.b = zArr;
        this.c = c61Var;
        this.d = c61Var2;
        this.e = s65Var;
        this.f = ym7Var;
        this.g = zArr2;
        this.h = wqbVar;
    }

    @Override // rfc
    public final void a(Object obj) {
        Boolean bool = (Boolean) obj;
        o65 o65Var = this.a;
        if (o65Var.m || o65Var.n) {
            return;
        }
        boolean booleanValue = bool.booleanValue();
        boolean[] zArr = this.b;
        if (booleanValue || zArr[0]) {
            c61 c61Var = this.c;
            c61Var.setEnabled(false);
            c61 c61Var2 = this.d;
            c61Var2.setEnabled(false);
            (bool.booleanValue() ? c61Var2 : c61Var).setLoading(true);
            this.e.e(o65Var, bool.booleanValue(), new e65(c61Var, c61Var2, this.f, this.g, this.h, o65Var, zArr));
        }
    }
}
