// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class u95 implements glc {
    public final /* synthetic */ ia5 a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ l61 c;
    public final /* synthetic */ l61 d;
    public final /* synthetic */ ma5 e;
    public final /* synthetic */ uq7 f;
    public final /* synthetic */ boolean[] g;
    public final /* synthetic */ iwb h;

    public /* synthetic */ u95(ia5 ia5Var, boolean[] zArr, l61 l61Var, l61 l61Var2, ma5 ma5Var, uq7 uq7Var, boolean[] zArr2, iwb iwbVar) {
        this.a = ia5Var;
        this.b = zArr;
        this.c = l61Var;
        this.d = l61Var2;
        this.e = ma5Var;
        this.f = uq7Var;
        this.g = zArr2;
        this.h = iwbVar;
    }

    @Override // glc
    public final void a(Object obj) {
        Boolean bool = (Boolean) obj;
        ia5 ia5Var = this.a;
        if (ia5Var.m || ia5Var.n) {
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
            this.e.e(ia5Var, bool.booleanValue(), new y95(l61Var, l61Var2, this.f, this.g, this.h, ia5Var, zArr));
        }
    }
}
