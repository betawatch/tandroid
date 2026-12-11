// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class t95 implements xkc {
    public final /* synthetic */ ha5 a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ l61 c;
    public final /* synthetic */ l61 d;
    public final /* synthetic */ la5 e;
    public final /* synthetic */ hq7 f;
    public final /* synthetic */ boolean[] g;
    public final /* synthetic */ ewb h;

    public /* synthetic */ t95(ha5 ha5Var, boolean[] zArr, l61 l61Var, l61 l61Var2, la5 la5Var, hq7 hq7Var, boolean[] zArr2, ewb ewbVar) {
        this.a = ha5Var;
        this.b = zArr;
        this.c = l61Var;
        this.d = l61Var2;
        this.e = la5Var;
        this.f = hq7Var;
        this.g = zArr2;
        this.h = ewbVar;
    }

    @Override // xkc
    public final void a(Object obj) {
        Boolean bool = (Boolean) obj;
        ha5 ha5Var = this.a;
        if (ha5Var.m || ha5Var.n) {
            return;
        }
        boolean booleanValue = bool.booleanValue();
        boolean[] zArr = this.b;
        if (booleanValue || zArr[0]) {
            l61 l61Var = this.c;
            l61Var.setEnabled(false);
            l61 l61Var2 = this.d;
            l61Var2.setEnabled(false);
            (bool.booleanValue() ? l61Var2 : l61Var).setLoading(true);
            this.e.e(ha5Var, bool.booleanValue(), new x95(l61Var, l61Var2, this.f, this.g, this.h, ha5Var, zArr));
        }
    }
}
