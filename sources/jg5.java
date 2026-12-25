// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class jg5 implements cxc {
    public final /* synthetic */ xg5 a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ d81 c;
    public final /* synthetic */ d81 d;
    public final /* synthetic */ bh5 e;
    public final /* synthetic */ jy7 f;
    public final /* synthetic */ boolean[] g;
    public final /* synthetic */ z6c h;

    public /* synthetic */ jg5(xg5 xg5Var, boolean[] zArr, d81 d81Var, d81 d81Var2, bh5 bh5Var, jy7 jy7Var, boolean[] zArr2, z6c z6cVar) {
        this.a = xg5Var;
        this.b = zArr;
        this.c = d81Var;
        this.d = d81Var2;
        this.e = bh5Var;
        this.f = jy7Var;
        this.g = zArr2;
        this.h = z6cVar;
    }

    @Override // cxc
    public final void a(Object obj) {
        Boolean bool = (Boolean) obj;
        xg5 xg5Var = this.a;
        if (xg5Var.m || xg5Var.n) {
            return;
        }
        boolean booleanValue = bool.booleanValue();
        boolean[] zArr = this.b;
        if (booleanValue || zArr[0]) {
            d81 d81Var = this.c;
            d81Var.setEnabled(false);
            d81 d81Var2 = this.d;
            d81Var2.setEnabled(false);
            (bool.booleanValue() ? d81Var2 : d81Var).setLoading(true);
            this.e.e(xg5Var, bool.booleanValue(), new ng5(d81Var, d81Var2, this.f, this.g, this.h, xg5Var, zArr));
        }
    }
}
