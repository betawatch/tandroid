// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final /* synthetic */ class f85 implements qic {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ b61 b;
    public final /* synthetic */ b61 c;
    public final /* synthetic */ vo7 d;
    public final /* synthetic */ stb e;
    public final /* synthetic */ p85 f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ f85(b61 b61Var, b61 b61Var2, t85 t85Var, p85 p85Var, vo7 vo7Var, stb stbVar, ph4 ph4Var) {
        this.b = b61Var;
        this.c = b61Var2;
        this.g = t85Var;
        this.f = p85Var;
        this.d = vo7Var;
        this.e = stbVar;
        this.h = ph4Var;
    }

    @Override // qic
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = false;
        Object obj2 = this.h;
        Object obj3 = this.g;
        switch (b) {
            case 0:
                t85 t85Var = (t85) obj3;
                ph4 ph4Var = (ph4) obj2;
                Boolean bool = (Boolean) obj;
                b61 b61Var = this.b;
                b61Var.setEnabled(false);
                b61 b61Var2 = this.c;
                b61Var2.setEnabled(false);
                (bool.booleanValue() ? b61Var2 : b61Var).setLoading(true);
                boolean booleanValue = bool.booleanValue();
                vo7 vo7Var = this.d;
                stb stbVar = this.e;
                p85 p85Var = this.f;
                t85Var.e(p85Var, booleanValue, new h85(b61Var, b61Var2, vo7Var, stbVar, ph4Var, p85Var));
                break;
            default:
                boolean[] zArr = (boolean[]) obj3;
                boolean[] zArr2 = (boolean[]) obj2;
                String str = (String) obj;
                b61 b61Var3 = this.b;
                b61Var3.setLoading(false);
                b61 b61Var4 = this.c;
                b61Var4.setLoading(false);
                vo7 vo7Var2 = this.d;
                if (str != null) {
                    if (!zArr[0]) {
                        c41.d0(str, vo7Var2.E, this.e);
                        p85 p85Var2 = this.f;
                        b61Var3.setEnabled(!p85Var2.n && zArr2[0]);
                        if (!p85Var2.n && !p85Var2.o) {
                            z = true;
                        }
                        b61Var4.setEnabled(z);
                        break;
                    } else {
                        c41.c0(str);
                        break;
                    }
                } else {
                    vo7Var2.dismiss();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ f85(b61 b61Var, b61 b61Var2, vo7 vo7Var, boolean[] zArr, stb stbVar, p85 p85Var, boolean[] zArr2) {
        this.b = b61Var;
        this.c = b61Var2;
        this.d = vo7Var;
        this.g = zArr;
        this.e = stbVar;
        this.f = p85Var;
        this.h = zArr2;
    }
}
