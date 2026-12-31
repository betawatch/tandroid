// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class i95 implements yjf {
    public final /* synthetic */ x95 a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ k61 c;
    public final /* synthetic */ k61 d;
    public final /* synthetic */ aa5 e;
    public final /* synthetic */ no7 f;
    public final /* synthetic */ boolean[] g;
    public final /* synthetic */ wue h;

    public /* synthetic */ i95(x95 x95Var, boolean[] zArr, k61 k61Var, k61 k61Var2, aa5 aa5Var, no7 no7Var, boolean[] zArr2, wue wueVar) {
        this.a = x95Var;
        this.b = zArr;
        this.c = k61Var;
        this.d = k61Var2;
        this.e = aa5Var;
        this.f = no7Var;
        this.g = zArr2;
        this.h = wueVar;
    }

    @Override // yjf
    public final void a(Object obj) {
        Boolean bool = (Boolean) obj;
        x95 x95Var = this.a;
        if (x95Var.m || x95Var.n) {
            return;
        }
        boolean booleanValue = bool.booleanValue();
        boolean[] zArr = this.b;
        if (booleanValue || zArr[0]) {
            k61 k61Var = this.c;
            k61Var.setEnabled(false);
            k61 k61Var2 = this.d;
            k61Var2.setEnabled(false);
            (bool.booleanValue() ? k61Var2 : k61Var).setLoading(true);
            this.e.e(x95Var, bool.booleanValue(), new m95(k61Var, k61Var2, this.f, this.g, this.h, x95Var, zArr));
        }
    }
}
