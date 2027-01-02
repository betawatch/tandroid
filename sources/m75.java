// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class m75 implements xjf {
    public final /* synthetic */ b85 a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ e61 c;
    public final /* synthetic */ e61 d;
    public final /* synthetic */ e85 e;
    public final /* synthetic */ zl7 f;
    public final /* synthetic */ boolean[] g;
    public final /* synthetic */ ave h;

    public /* synthetic */ m75(b85 b85Var, boolean[] zArr, e61 e61Var, e61 e61Var2, e85 e85Var, zl7 zl7Var, boolean[] zArr2, ave aveVar) {
        this.a = b85Var;
        this.b = zArr;
        this.c = e61Var;
        this.d = e61Var2;
        this.e = e85Var;
        this.f = zl7Var;
        this.g = zArr2;
        this.h = aveVar;
    }

    @Override // xjf
    public final void a(Object obj) {
        Boolean bool = (Boolean) obj;
        b85 b85Var = this.a;
        if (b85Var.m || b85Var.n) {
            return;
        }
        boolean booleanValue = bool.booleanValue();
        boolean[] zArr = this.b;
        if (booleanValue || zArr[0]) {
            e61 e61Var = this.c;
            e61Var.setEnabled(false);
            e61 e61Var2 = this.d;
            e61Var2.setEnabled(false);
            (bool.booleanValue() ? e61Var2 : e61Var).setLoading(true);
            this.e.e(b85Var, bool.booleanValue(), new q75(e61Var, e61Var2, this.f, this.g, this.h, b85Var, zArr));
        }
    }
}
