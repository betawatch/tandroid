// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class f75 implements vhc {
    public final /* synthetic */ t75 a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ o51 c;
    public final /* synthetic */ o51 d;
    public final /* synthetic */ x75 e;
    public final /* synthetic */ fo7 f;
    public final /* synthetic */ boolean[] g;
    public final /* synthetic */ atb h;

    public /* synthetic */ f75(t75 t75Var, boolean[] zArr, o51 o51Var, o51 o51Var2, x75 x75Var, fo7 fo7Var, boolean[] zArr2, atb atbVar) {
        this.a = t75Var;
        this.b = zArr;
        this.c = o51Var;
        this.d = o51Var2;
        this.e = x75Var;
        this.f = fo7Var;
        this.g = zArr2;
        this.h = atbVar;
    }

    @Override // vhc
    public final void a(Object obj) {
        Boolean bool = (Boolean) obj;
        t75 t75Var = this.a;
        if (t75Var.m || t75Var.n) {
            return;
        }
        boolean booleanValue = bool.booleanValue();
        boolean[] zArr = this.b;
        if (booleanValue || zArr[0]) {
            o51 o51Var = this.c;
            o51Var.setEnabled(false);
            o51 o51Var2 = this.d;
            o51Var2.setEnabled(false);
            (bool.booleanValue() ? o51Var2 : o51Var).setLoading(true);
            this.e.e(t75Var, bool.booleanValue(), new j75(o51Var, o51Var2, this.f, this.g, this.h, t75Var, zArr));
        }
    }
}
