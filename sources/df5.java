// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class df5 implements yvc {
    public final /* synthetic */ sf5 a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ f71 c;
    public final /* synthetic */ f71 d;
    public final /* synthetic */ wf5 e;
    public final /* synthetic */ mx7 f;
    public final /* synthetic */ boolean[] g;
    public final /* synthetic */ f6c h;

    public /* synthetic */ df5(sf5 sf5Var, boolean[] zArr, f71 f71Var, f71 f71Var2, wf5 wf5Var, mx7 mx7Var, boolean[] zArr2, f6c f6cVar) {
        this.a = sf5Var;
        this.b = zArr;
        this.c = f71Var;
        this.d = f71Var2;
        this.e = wf5Var;
        this.f = mx7Var;
        this.g = zArr2;
        this.h = f6cVar;
    }

    @Override // yvc
    public final void a(Object obj) {
        Boolean bool = (Boolean) obj;
        sf5 sf5Var = this.a;
        if (sf5Var.m || sf5Var.n) {
            return;
        }
        boolean booleanValue = bool.booleanValue();
        boolean[] zArr = this.b;
        if (booleanValue || zArr[0]) {
            f71 f71Var = this.c;
            f71Var.setEnabled(false);
            f71 f71Var2 = this.d;
            f71Var2.setEnabled(false);
            (bool.booleanValue() ? f71Var2 : f71Var).setLoading(true);
            this.e.e(sf5Var, bool.booleanValue(), new if5(f71Var, f71Var2, this.f, this.g, this.h, sf5Var, zArr));
        }
    }
}
