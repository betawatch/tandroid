// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class if5 implements yvc {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ f71 b;
    public final /* synthetic */ f71 c;
    public final /* synthetic */ mx7 d;
    public final /* synthetic */ f6c e;
    public final /* synthetic */ sf5 f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ if5(f71 f71Var, f71 f71Var2, wf5 wf5Var, sf5 sf5Var, mx7 mx7Var, f6c f6cVar, dn4 dn4Var) {
        this.b = f71Var;
        this.c = f71Var2;
        this.g = wf5Var;
        this.f = sf5Var;
        this.d = mx7Var;
        this.e = f6cVar;
        this.h = dn4Var;
    }

    @Override // yvc
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = false;
        Object obj2 = this.h;
        Object obj3 = this.g;
        switch (b) {
            case 0:
                wf5 wf5Var = (wf5) obj3;
                dn4 dn4Var = (dn4) obj2;
                Boolean bool = (Boolean) obj;
                f71 f71Var = this.b;
                f71Var.setEnabled(false);
                f71 f71Var2 = this.c;
                f71Var2.setEnabled(false);
                (bool.booleanValue() ? f71Var2 : f71Var).setLoading(true);
                boolean booleanValue = bool.booleanValue();
                mx7 mx7Var = this.d;
                f6c f6cVar = this.e;
                sf5 sf5Var = this.f;
                wf5Var.e(sf5Var, booleanValue, new kf5(f71Var, f71Var2, mx7Var, f6cVar, dn4Var, sf5Var));
                break;
            default:
                boolean[] zArr = (boolean[]) obj3;
                boolean[] zArr2 = (boolean[]) obj2;
                String str = (String) obj;
                f71 f71Var3 = this.b;
                f71Var3.setLoading(false);
                f71 f71Var4 = this.c;
                f71Var4.setLoading(false);
                mx7 mx7Var2 = this.d;
                if (str != null) {
                    if (!zArr[0]) {
                        d51.d0(str, mx7Var2.H, this.e);
                        sf5 sf5Var2 = this.f;
                        f71Var3.setEnabled(!sf5Var2.n && zArr2[0]);
                        if (!sf5Var2.n && !sf5Var2.o) {
                            z = true;
                        }
                        f71Var4.setEnabled(z);
                        break;
                    } else {
                        d51.c0(str);
                        break;
                    }
                } else {
                    mx7Var2.dismiss();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ if5(f71 f71Var, f71 f71Var2, mx7 mx7Var, boolean[] zArr, f6c f6cVar, sf5 sf5Var, boolean[] zArr2) {
        this.b = f71Var;
        this.c = f71Var2;
        this.d = mx7Var;
        this.g = zArr;
        this.e = f6cVar;
        this.f = sf5Var;
        this.h = zArr2;
    }
}
