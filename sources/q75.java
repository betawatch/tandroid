// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class q75 implements xjf {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ e61 b;
    public final /* synthetic */ e61 c;
    public final /* synthetic */ zl7 d;
    public final /* synthetic */ ave e;
    public final /* synthetic */ b85 f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ q75(e61 e61Var, e61 e61Var2, e85 e85Var, b85 b85Var, zl7 zl7Var, ave aveVar, pf4 pf4Var) {
        this.b = e61Var;
        this.c = e61Var2;
        this.g = e85Var;
        this.f = b85Var;
        this.d = zl7Var;
        this.e = aveVar;
        this.h = pf4Var;
    }

    @Override // xjf
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = false;
        Object obj2 = this.h;
        Object obj3 = this.g;
        switch (b) {
            case 0:
                e85 e85Var = (e85) obj3;
                pf4 pf4Var = (pf4) obj2;
                Boolean bool = (Boolean) obj;
                e61 e61Var = this.b;
                e61Var.setEnabled(false);
                e61 e61Var2 = this.c;
                e61Var2.setEnabled(false);
                (bool.booleanValue() ? e61Var2 : e61Var).setLoading(true);
                boolean booleanValue = bool.booleanValue();
                zl7 zl7Var = this.d;
                ave aveVar = this.e;
                b85 b85Var = this.f;
                e85Var.e(b85Var, booleanValue, new s75(e61Var, e61Var2, zl7Var, aveVar, pf4Var, b85Var));
                break;
            default:
                boolean[] zArr = (boolean[]) obj3;
                boolean[] zArr2 = (boolean[]) obj2;
                String str = (String) obj;
                e61 e61Var3 = this.b;
                e61Var3.setLoading(false);
                e61 e61Var4 = this.c;
                e61Var4.setLoading(false);
                zl7 zl7Var2 = this.d;
                if (str != null) {
                    if (!zArr[0]) {
                        d41.e0(str, zl7Var2.H, this.e);
                        b85 b85Var2 = this.f;
                        e61Var3.setEnabled(!b85Var2.n && zArr2[0]);
                        if (!b85Var2.n && !b85Var2.o) {
                            z = true;
                        }
                        e61Var4.setEnabled(z);
                        break;
                    } else {
                        d41.d0(str);
                        break;
                    }
                } else {
                    zl7Var2.dismiss();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ q75(e61 e61Var, e61 e61Var2, zl7 zl7Var, boolean[] zArr, ave aveVar, b85 b85Var, boolean[] zArr2) {
        this.b = e61Var;
        this.c = e61Var2;
        this.d = zl7Var;
        this.g = zArr;
        this.e = aveVar;
        this.f = b85Var;
        this.h = zArr2;
    }
}
