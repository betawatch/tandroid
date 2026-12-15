// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ma5 implements xmc {
    public final /* synthetic */ ab5 a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ o61 c;
    public final /* synthetic */ o61 d;
    public final /* synthetic */ eb5 e;
    public final /* synthetic */ gr7 f;
    public final /* synthetic */ boolean[] g;
    public final /* synthetic */ yxb h;

    public /* synthetic */ ma5(ab5 ab5Var, boolean[] zArr, o61 o61Var, o61 o61Var2, eb5 eb5Var, gr7 gr7Var, boolean[] zArr2, yxb yxbVar) {
        this.a = ab5Var;
        this.b = zArr;
        this.c = o61Var;
        this.d = o61Var2;
        this.e = eb5Var;
        this.f = gr7Var;
        this.g = zArr2;
        this.h = yxbVar;
    }

    @Override // xmc
    public final void a(Object obj) {
        Boolean bool = (Boolean) obj;
        ab5 ab5Var = this.a;
        if (ab5Var.m || ab5Var.n) {
            return;
        }
        boolean booleanValue = bool.booleanValue();
        boolean[] zArr = this.b;
        if (booleanValue || zArr[0]) {
            o61 o61Var = this.c;
            o61Var.setEnabled(false);
            o61 o61Var2 = this.d;
            o61Var2.setEnabled(false);
            (bool.booleanValue() ? o61Var2 : o61Var).setLoading(true);
            this.e.e(ab5Var, bool.booleanValue(), new qa5(o61Var, o61Var2, this.f, this.g, this.h, ab5Var, zArr));
        }
    }
}
