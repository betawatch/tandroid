// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ac5 implements d8f {
    public final /* synthetic */ pc5 a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ v61 c;
    public final /* synthetic */ v61 d;
    public final /* synthetic */ sc5 e;
    public final /* synthetic */ or7 f;
    public final /* synthetic */ boolean[] g;
    public final /* synthetic */ wie h;

    public /* synthetic */ ac5(pc5 pc5Var, boolean[] zArr, v61 v61Var, v61 v61Var2, sc5 sc5Var, or7 or7Var, boolean[] zArr2, wie wieVar) {
        this.a = pc5Var;
        this.b = zArr;
        this.c = v61Var;
        this.d = v61Var2;
        this.e = sc5Var;
        this.f = or7Var;
        this.g = zArr2;
        this.h = wieVar;
    }

    @Override // d8f
    public final void a(Object obj) {
        Boolean bool = (Boolean) obj;
        pc5 pc5Var = this.a;
        if (pc5Var.m || pc5Var.n) {
            return;
        }
        boolean booleanValue = bool.booleanValue();
        boolean[] zArr = this.b;
        if (booleanValue || zArr[0]) {
            v61 v61Var = this.c;
            v61Var.setEnabled(false);
            v61 v61Var2 = this.d;
            v61Var2.setEnabled(false);
            (bool.booleanValue() ? v61Var2 : v61Var).setLoading(true);
            this.e.e(pc5Var, bool.booleanValue(), new ec5(v61Var, v61Var2, this.f, this.g, this.h, pc5Var, zArr));
        }
    }
}
