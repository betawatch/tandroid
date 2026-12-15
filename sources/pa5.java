// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class pa5 implements cnc {
    public final /* synthetic */ eb5 a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ o61 c;
    public final /* synthetic */ o61 d;
    public final /* synthetic */ ib5 e;
    public final /* synthetic */ jr7 f;
    public final /* synthetic */ boolean[] g;
    public final /* synthetic */ cyb h;

    public /* synthetic */ pa5(eb5 eb5Var, boolean[] zArr, o61 o61Var, o61 o61Var2, ib5 ib5Var, jr7 jr7Var, boolean[] zArr2, cyb cybVar) {
        this.a = eb5Var;
        this.b = zArr;
        this.c = o61Var;
        this.d = o61Var2;
        this.e = ib5Var;
        this.f = jr7Var;
        this.g = zArr2;
        this.h = cybVar;
    }

    @Override // cnc
    public final void a(Object obj) {
        Boolean bool = (Boolean) obj;
        eb5 eb5Var = this.a;
        if (eb5Var.m || eb5Var.n) {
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
            this.e.e(eb5Var, bool.booleanValue(), new ua5(o61Var, o61Var2, this.f, this.g, this.h, eb5Var, zArr));
        }
    }
}
