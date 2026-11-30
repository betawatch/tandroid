// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class m65 implements ngc {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ d51 b;
    public final /* synthetic */ d51 c;
    public final /* synthetic */ fn7 d;
    public final /* synthetic */ trb e;
    public final /* synthetic */ w65 f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ m65(d51 d51Var, d51 d51Var2, a75 a75Var, w65 w65Var, fn7 fn7Var, trb trbVar, uf4 uf4Var) {
        this.b = d51Var;
        this.c = d51Var2;
        this.g = a75Var;
        this.f = w65Var;
        this.d = fn7Var;
        this.e = trbVar;
        this.h = uf4Var;
    }

    @Override // ngc
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = false;
        Object obj2 = this.h;
        Object obj3 = this.g;
        switch (b) {
            case 0:
                a75 a75Var = (a75) obj3;
                uf4 uf4Var = (uf4) obj2;
                Boolean bool = (Boolean) obj;
                d51 d51Var = this.b;
                d51Var.setEnabled(false);
                d51 d51Var2 = this.c;
                d51Var2.setEnabled(false);
                (bool.booleanValue() ? d51Var2 : d51Var).setLoading(true);
                boolean booleanValue = bool.booleanValue();
                fn7 fn7Var = this.d;
                trb trbVar = this.e;
                w65 w65Var = this.f;
                a75Var.e(w65Var, booleanValue, new o65(d51Var, d51Var2, fn7Var, trbVar, uf4Var, w65Var));
                break;
            default:
                boolean[] zArr = (boolean[]) obj3;
                boolean[] zArr2 = (boolean[]) obj2;
                String str = (String) obj;
                d51 d51Var3 = this.b;
                d51Var3.setLoading(false);
                d51 d51Var4 = this.c;
                d51Var4.setLoading(false);
                fn7 fn7Var2 = this.d;
                if (str != null) {
                    if (!zArr[0]) {
                        e31.d0(str, fn7Var2.F, this.e);
                        w65 w65Var2 = this.f;
                        d51Var3.setEnabled(!w65Var2.n && zArr2[0]);
                        if (!w65Var2.n && !w65Var2.o) {
                            z = true;
                        }
                        d51Var4.setEnabled(z);
                        break;
                    } else {
                        e31.c0(str);
                        break;
                    }
                } else {
                    fn7Var2.dismiss();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ m65(d51 d51Var, d51 d51Var2, fn7 fn7Var, boolean[] zArr, trb trbVar, w65 w65Var, boolean[] zArr2) {
        this.b = d51Var;
        this.c = d51Var2;
        this.d = fn7Var;
        this.g = zArr;
        this.e = trbVar;
        this.f = w65Var;
        this.h = zArr2;
    }
}
