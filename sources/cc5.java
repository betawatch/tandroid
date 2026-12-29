// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class cc5 implements ubf {
    public final /* synthetic */ rc5 a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ w61 c;
    public final /* synthetic */ w61 d;
    public final /* synthetic */ uc5 e;
    public final /* synthetic */ ts7 f;
    public final /* synthetic */ boolean[] g;
    public final /* synthetic */ ule h;

    public /* synthetic */ cc5(rc5 rc5Var, boolean[] zArr, w61 w61Var, w61 w61Var2, uc5 uc5Var, ts7 ts7Var, boolean[] zArr2, ule uleVar) {
        this.a = rc5Var;
        this.b = zArr;
        this.c = w61Var;
        this.d = w61Var2;
        this.e = uc5Var;
        this.f = ts7Var;
        this.g = zArr2;
        this.h = uleVar;
    }

    @Override // ubf
    public final void a(Object obj) {
        Boolean bool = (Boolean) obj;
        rc5 rc5Var = this.a;
        if (rc5Var.m || rc5Var.n) {
            return;
        }
        boolean booleanValue = bool.booleanValue();
        boolean[] zArr = this.b;
        if (booleanValue || zArr[0]) {
            w61 w61Var = this.c;
            w61Var.setEnabled(false);
            w61 w61Var2 = this.d;
            w61Var2.setEnabled(false);
            (bool.booleanValue() ? w61Var2 : w61Var).setLoading(true);
            this.e.e(rc5Var, bool.booleanValue(), new gc5(w61Var, w61Var2, this.f, this.g, this.h, rc5Var, zArr));
        }
    }
}
