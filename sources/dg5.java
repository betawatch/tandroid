// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class dg5 implements ege {
    public final /* synthetic */ rg5 a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ y71 c;
    public final /* synthetic */ y71 d;
    public final /* synthetic */ ug5 e;
    public final /* synthetic */ gy7 f;
    public final /* synthetic */ boolean[] g;
    public final /* synthetic */ bqd h;

    public /* synthetic */ dg5(rg5 rg5Var, boolean[] zArr, y71 y71Var, y71 y71Var2, ug5 ug5Var, gy7 gy7Var, boolean[] zArr2, bqd bqdVar) {
        this.a = rg5Var;
        this.b = zArr;
        this.c = y71Var;
        this.d = y71Var2;
        this.e = ug5Var;
        this.f = gy7Var;
        this.g = zArr2;
        this.h = bqdVar;
    }

    @Override // ege
    public final void a(Object obj) {
        Boolean bool = (Boolean) obj;
        rg5 rg5Var = this.a;
        if (rg5Var.m || rg5Var.n) {
            return;
        }
        boolean booleanValue = bool.booleanValue();
        boolean[] zArr = this.b;
        if (booleanValue || zArr[0]) {
            y71 y71Var = this.c;
            y71Var.setEnabled(false);
            y71 y71Var2 = this.d;
            y71Var2.setEnabled(false);
            (bool.booleanValue() ? y71Var2 : y71Var).setLoading(true);
            this.e.e(rg5Var, bool.booleanValue(), new hg5(y71Var, y71Var2, this.f, this.g, this.h, rg5Var, zArr));
        }
    }
}
