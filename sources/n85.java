// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class n85 implements fkc {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ b61 b;
    public final /* synthetic */ b61 c;
    public final /* synthetic */ gp7 d;
    public final /* synthetic */ hvb e;
    public final /* synthetic */ x85 f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ n85(b61 b61Var, b61 b61Var2, b95 b95Var, x85 x85Var, gp7 gp7Var, hvb hvbVar, ai4 ai4Var) {
        this.b = b61Var;
        this.c = b61Var2;
        this.g = b95Var;
        this.f = x85Var;
        this.d = gp7Var;
        this.e = hvbVar;
        this.h = ai4Var;
    }

    @Override // fkc
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = false;
        Object obj2 = this.h;
        Object obj3 = this.g;
        switch (b) {
            case 0:
                b95 b95Var = (b95) obj3;
                ai4 ai4Var = (ai4) obj2;
                Boolean bool = (Boolean) obj;
                b61 b61Var = this.b;
                b61Var.setEnabled(false);
                b61 b61Var2 = this.c;
                b61Var2.setEnabled(false);
                (bool.booleanValue() ? b61Var2 : b61Var).setLoading(true);
                boolean booleanValue = bool.booleanValue();
                gp7 gp7Var = this.d;
                hvb hvbVar = this.e;
                x85 x85Var = this.f;
                b95Var.e(x85Var, booleanValue, new p85(b61Var, b61Var2, gp7Var, hvbVar, ai4Var, x85Var));
                break;
            default:
                boolean[] zArr = (boolean[]) obj3;
                boolean[] zArr2 = (boolean[]) obj2;
                String str = (String) obj;
                b61 b61Var3 = this.b;
                b61Var3.setLoading(false);
                b61 b61Var4 = this.c;
                b61Var4.setLoading(false);
                gp7 gp7Var2 = this.d;
                if (str != null) {
                    if (!zArr[0]) {
                        c41.d0(str, gp7Var2.E, this.e);
                        x85 x85Var2 = this.f;
                        b61Var3.setEnabled(!x85Var2.n && zArr2[0]);
                        if (!x85Var2.n && !x85Var2.o) {
                            z = true;
                        }
                        b61Var4.setEnabled(z);
                        break;
                    } else {
                        c41.c0(str);
                        break;
                    }
                } else {
                    gp7Var2.dismiss();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ n85(b61 b61Var, b61 b61Var2, gp7 gp7Var, boolean[] zArr, hvb hvbVar, x85 x85Var, boolean[] zArr2) {
        this.b = b61Var;
        this.c = b61Var2;
        this.d = gp7Var;
        this.g = zArr;
        this.e = hvbVar;
        this.f = x85Var;
        this.h = zArr2;
    }
}
