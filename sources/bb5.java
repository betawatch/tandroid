// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final /* synthetic */ class bb5 implements cqc {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ l61 b;
    public final /* synthetic */ l61 c;
    public final /* synthetic */ ls7 d;
    public final /* synthetic */ k0c e;
    public final /* synthetic */ lb5 f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ bb5(l61 l61Var, l61 l61Var2, pb5 pb5Var, lb5 lb5Var, ls7 ls7Var, k0c k0cVar, ui4 ui4Var) {
        this.b = l61Var;
        this.c = l61Var2;
        this.g = pb5Var;
        this.f = lb5Var;
        this.d = ls7Var;
        this.e = k0cVar;
        this.h = ui4Var;
    }

    @Override // cqc
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = false;
        Object obj2 = this.h;
        Object obj3 = this.g;
        switch (b) {
            case 0:
                pb5 pb5Var = (pb5) obj3;
                ui4 ui4Var = (ui4) obj2;
                Boolean bool = (Boolean) obj;
                l61 l61Var = this.b;
                l61Var.setEnabled(false);
                l61 l61Var2 = this.c;
                l61Var2.setEnabled(false);
                (bool.booleanValue() ? l61Var2 : l61Var).setLoading(true);
                boolean booleanValue = bool.booleanValue();
                ls7 ls7Var = this.d;
                k0c k0cVar = this.e;
                lb5 lb5Var = this.f;
                pb5Var.e(lb5Var, booleanValue, new db5(l61Var, l61Var2, ls7Var, k0cVar, ui4Var, lb5Var));
                break;
            default:
                boolean[] zArr = (boolean[]) obj3;
                boolean[] zArr2 = (boolean[]) obj2;
                String str = (String) obj;
                l61 l61Var3 = this.b;
                l61Var3.setLoading(false);
                l61 l61Var4 = this.c;
                l61Var4.setLoading(false);
                ls7 ls7Var2 = this.d;
                if (str != null) {
                    if (!zArr[0]) {
                        j41.d0(str, ls7Var2.E, this.e);
                        lb5 lb5Var2 = this.f;
                        l61Var3.setEnabled(!lb5Var2.n && zArr2[0]);
                        if (!lb5Var2.n && !lb5Var2.o) {
                            z = true;
                        }
                        l61Var4.setEnabled(z);
                        break;
                    } else {
                        j41.c0(str);
                        break;
                    }
                } else {
                    ls7Var2.dismiss();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ bb5(l61 l61Var, l61 l61Var2, ls7 ls7Var, boolean[] zArr, k0c k0cVar, lb5 lb5Var, boolean[] zArr2) {
        this.b = l61Var;
        this.c = l61Var2;
        this.d = ls7Var;
        this.g = zArr;
        this.e = k0cVar;
        this.f = lb5Var;
        this.h = zArr2;
    }
}
