// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class j85 implements fkc {
    public final /* synthetic */ x85 a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ b61 c;
    public final /* synthetic */ b61 d;
    public final /* synthetic */ b95 e;
    public final /* synthetic */ gp7 f;
    public final /* synthetic */ boolean[] g;
    public final /* synthetic */ hvb h;

    public /* synthetic */ j85(x85 x85Var, boolean[] zArr, b61 b61Var, b61 b61Var2, b95 b95Var, gp7 gp7Var, boolean[] zArr2, hvb hvbVar) {
        this.a = x85Var;
        this.b = zArr;
        this.c = b61Var;
        this.d = b61Var2;
        this.e = b95Var;
        this.f = gp7Var;
        this.g = zArr2;
        this.h = hvbVar;
    }

    @Override // fkc
    public final void a(Object obj) {
        Boolean bool = (Boolean) obj;
        x85 x85Var = this.a;
        if (x85Var.m || x85Var.n) {
            return;
        }
        boolean booleanValue = bool.booleanValue();
        boolean[] zArr = this.b;
        if (booleanValue || zArr[0]) {
            b61 b61Var = this.c;
            b61Var.setEnabled(false);
            b61 b61Var2 = this.d;
            b61Var2.setEnabled(false);
            (bool.booleanValue() ? b61Var2 : b61Var).setLoading(true);
            this.e.e(x85Var, bool.booleanValue(), new n85(b61Var, b61Var2, this.f, this.g, this.h, x85Var, zArr));
        }
    }
}
