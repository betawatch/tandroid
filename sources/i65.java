// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class i65 implements ngc {
    public final /* synthetic */ w65 a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ d51 c;
    public final /* synthetic */ d51 d;
    public final /* synthetic */ a75 e;
    public final /* synthetic */ fn7 f;
    public final /* synthetic */ boolean[] g;
    public final /* synthetic */ trb h;

    public /* synthetic */ i65(w65 w65Var, boolean[] zArr, d51 d51Var, d51 d51Var2, a75 a75Var, fn7 fn7Var, boolean[] zArr2, trb trbVar) {
        this.a = w65Var;
        this.b = zArr;
        this.c = d51Var;
        this.d = d51Var2;
        this.e = a75Var;
        this.f = fn7Var;
        this.g = zArr2;
        this.h = trbVar;
    }

    @Override // ngc
    public final void a(Object obj) {
        Boolean bool = (Boolean) obj;
        w65 w65Var = this.a;
        if (w65Var.m || w65Var.n) {
            return;
        }
        boolean booleanValue = bool.booleanValue();
        boolean[] zArr = this.b;
        if (booleanValue || zArr[0]) {
            d51 d51Var = this.c;
            d51Var.setEnabled(false);
            d51 d51Var2 = this.d;
            d51Var2.setEnabled(false);
            (bool.booleanValue() ? d51Var2 : d51Var).setLoading(true);
            this.e.e(w65Var, bool.booleanValue(), new m65(d51Var, d51Var2, this.f, this.g, this.h, w65Var, zArr));
        }
    }
}
