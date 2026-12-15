// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ra5 implements zmc {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ o61 b;
    public final /* synthetic */ o61 c;
    public final /* synthetic */ hr7 d;
    public final /* synthetic */ ayb e;
    public final /* synthetic */ bb5 f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ ra5(o61 o61Var, o61 o61Var2, fb5 fb5Var, bb5 bb5Var, hr7 hr7Var, ayb aybVar, pj4 pj4Var) {
        this.b = o61Var;
        this.c = o61Var2;
        this.g = fb5Var;
        this.f = bb5Var;
        this.d = hr7Var;
        this.e = aybVar;
        this.h = pj4Var;
    }

    @Override // zmc
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = false;
        Object obj2 = this.h;
        Object obj3 = this.g;
        switch (b) {
            case 0:
                fb5 fb5Var = (fb5) obj3;
                pj4 pj4Var = (pj4) obj2;
                Boolean bool = (Boolean) obj;
                o61 o61Var = this.b;
                o61Var.setEnabled(false);
                o61 o61Var2 = this.c;
                o61Var2.setEnabled(false);
                (bool.booleanValue() ? o61Var2 : o61Var).setLoading(true);
                boolean booleanValue = bool.booleanValue();
                hr7 hr7Var = this.d;
                ayb aybVar = this.e;
                bb5 bb5Var = this.f;
                fb5Var.e(bb5Var, booleanValue, new ta5(o61Var, o61Var2, hr7Var, aybVar, pj4Var, bb5Var));
                break;
            default:
                boolean[] zArr = (boolean[]) obj3;
                boolean[] zArr2 = (boolean[]) obj2;
                String str = (String) obj;
                o61 o61Var3 = this.b;
                o61Var3.setLoading(false);
                o61 o61Var4 = this.c;
                o61Var4.setLoading(false);
                hr7 hr7Var2 = this.d;
                if (str != null) {
                    if (!zArr[0]) {
                        m41.d0(str, hr7Var2.E, this.e);
                        bb5 bb5Var2 = this.f;
                        o61Var3.setEnabled(!bb5Var2.n && zArr2[0]);
                        if (!bb5Var2.n && !bb5Var2.o) {
                            z = true;
                        }
                        o61Var4.setEnabled(z);
                        break;
                    } else {
                        m41.c0(str);
                        break;
                    }
                } else {
                    hr7Var2.dismiss();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ ra5(o61 o61Var, o61 o61Var2, hr7 hr7Var, boolean[] zArr, ayb aybVar, bb5 bb5Var, boolean[] zArr2) {
        this.b = o61Var;
        this.c = o61Var2;
        this.d = hr7Var;
        this.g = zArr;
        this.e = aybVar;
        this.f = bb5Var;
        this.h = zArr2;
    }
}
