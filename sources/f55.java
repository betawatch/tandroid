// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class f55 implements gfc {
    public final /* synthetic */ t55 a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ d51 c;
    public final /* synthetic */ d51 d;
    public final /* synthetic */ x55 e;
    public final /* synthetic */ dm7 f;
    public final /* synthetic */ boolean[] g;
    public final /* synthetic */ kqb h;

    public /* synthetic */ f55(t55 t55Var, boolean[] zArr, d51 d51Var, d51 d51Var2, x55 x55Var, dm7 dm7Var, boolean[] zArr2, kqb kqbVar) {
        this.a = t55Var;
        this.b = zArr;
        this.c = d51Var;
        this.d = d51Var2;
        this.e = x55Var;
        this.f = dm7Var;
        this.g = zArr2;
        this.h = kqbVar;
    }

    @Override // gfc
    public final void a(Object obj) {
        Boolean bool = (Boolean) obj;
        t55 t55Var = this.a;
        if (t55Var.m || t55Var.n) {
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
            this.e.e(t55Var, bool.booleanValue(), new j55(d51Var, d51Var2, this.f, this.g, this.h, t55Var, zArr));
        }
    }
}
