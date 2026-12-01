// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class g75 implements shc {
    public final /* synthetic */ u75 a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ o51 c;
    public final /* synthetic */ o51 d;
    public final /* synthetic */ y75 e;
    public final /* synthetic */ fo7 f;
    public final /* synthetic */ boolean[] g;
    public final /* synthetic */ ysb h;

    public /* synthetic */ g75(u75 u75Var, boolean[] zArr, o51 o51Var, o51 o51Var2, y75 y75Var, fo7 fo7Var, boolean[] zArr2, ysb ysbVar) {
        this.a = u75Var;
        this.b = zArr;
        this.c = o51Var;
        this.d = o51Var2;
        this.e = y75Var;
        this.f = fo7Var;
        this.g = zArr2;
        this.h = ysbVar;
    }

    @Override // shc
    public final void a(Object obj) {
        Boolean bool = (Boolean) obj;
        u75 u75Var = this.a;
        if (u75Var.m || u75Var.n) {
            return;
        }
        boolean booleanValue = bool.booleanValue();
        boolean[] zArr = this.b;
        if (booleanValue || zArr[0]) {
            o51 o51Var = this.c;
            o51Var.setEnabled(false);
            o51 o51Var2 = this.d;
            o51Var2.setEnabled(false);
            (bool.booleanValue() ? o51Var2 : o51Var).setLoading(true);
            this.e.e(u75Var, bool.booleanValue(), new k75(o51Var, o51Var2, this.f, this.g, this.h, u75Var, zArr));
        }
    }
}
