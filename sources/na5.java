// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class na5 implements zmc {
    public final /* synthetic */ bb5 a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ o61 c;
    public final /* synthetic */ o61 d;
    public final /* synthetic */ fb5 e;
    public final /* synthetic */ hr7 f;
    public final /* synthetic */ boolean[] g;
    public final /* synthetic */ ayb h;

    public /* synthetic */ na5(bb5 bb5Var, boolean[] zArr, o61 o61Var, o61 o61Var2, fb5 fb5Var, hr7 hr7Var, boolean[] zArr2, ayb aybVar) {
        this.a = bb5Var;
        this.b = zArr;
        this.c = o61Var;
        this.d = o61Var2;
        this.e = fb5Var;
        this.f = hr7Var;
        this.g = zArr2;
        this.h = aybVar;
    }

    @Override // zmc
    public final void a(Object obj) {
        Boolean bool = (Boolean) obj;
        bb5 bb5Var = this.a;
        if (bb5Var.m || bb5Var.n) {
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
            this.e.e(bb5Var, bool.booleanValue(), new ra5(o61Var, o61Var2, this.f, this.g, this.h, bb5Var, zArr));
        }
    }
}
