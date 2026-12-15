// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ka5 implements qmc {
    public final /* synthetic */ ya5 a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ o61 c;
    public final /* synthetic */ o61 d;
    public final /* synthetic */ cb5 e;
    public final /* synthetic */ dr7 f;
    public final /* synthetic */ boolean[] g;
    public final /* synthetic */ rxb h;

    public /* synthetic */ ka5(ya5 ya5Var, boolean[] zArr, o61 o61Var, o61 o61Var2, cb5 cb5Var, dr7 dr7Var, boolean[] zArr2, rxb rxbVar) {
        this.a = ya5Var;
        this.b = zArr;
        this.c = o61Var;
        this.d = o61Var2;
        this.e = cb5Var;
        this.f = dr7Var;
        this.g = zArr2;
        this.h = rxbVar;
    }

    @Override // qmc
    public final void a(Object obj) {
        Boolean bool = (Boolean) obj;
        ya5 ya5Var = this.a;
        if (ya5Var.m || ya5Var.n) {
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
            this.e.e(ya5Var, bool.booleanValue(), new oa5(o61Var, o61Var2, this.f, this.g, this.h, ya5Var, zArr));
        }
    }
}
