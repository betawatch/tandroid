// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class gc5 implements ubf {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ w61 b;
    public final /* synthetic */ w61 c;
    public final /* synthetic */ ts7 d;
    public final /* synthetic */ ule e;
    public final /* synthetic */ rc5 f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ gc5(w61 w61Var, w61 w61Var2, uc5 uc5Var, rc5 rc5Var, ts7 ts7Var, ule uleVar, oj4 oj4Var) {
        this.b = w61Var;
        this.c = w61Var2;
        this.g = uc5Var;
        this.f = rc5Var;
        this.d = ts7Var;
        this.e = uleVar;
        this.h = oj4Var;
    }

    @Override // ubf
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = false;
        Object obj2 = this.h;
        Object obj3 = this.g;
        switch (b) {
            case 0:
                uc5 uc5Var = (uc5) obj3;
                oj4 oj4Var = (oj4) obj2;
                Boolean bool = (Boolean) obj;
                w61 w61Var = this.b;
                w61Var.setEnabled(false);
                w61 w61Var2 = this.c;
                w61Var2.setEnabled(false);
                (bool.booleanValue() ? w61Var2 : w61Var).setLoading(true);
                boolean booleanValue = bool.booleanValue();
                ts7 ts7Var = this.d;
                ule uleVar = this.e;
                rc5 rc5Var = this.f;
                uc5Var.e(rc5Var, booleanValue, new ic5(w61Var, w61Var2, ts7Var, uleVar, oj4Var, rc5Var));
                break;
            default:
                boolean[] zArr = (boolean[]) obj3;
                boolean[] zArr2 = (boolean[]) obj2;
                String str = (String) obj;
                w61 w61Var3 = this.b;
                w61Var3.setLoading(false);
                w61 w61Var4 = this.c;
                w61Var4.setLoading(false);
                ts7 ts7Var2 = this.d;
                if (str != null) {
                    if (!zArr[0]) {
                        v41.d0(str, ts7Var2.H, this.e);
                        rc5 rc5Var2 = this.f;
                        w61Var3.setEnabled(!rc5Var2.n && zArr2[0]);
                        if (!rc5Var2.n && !rc5Var2.o) {
                            z = true;
                        }
                        w61Var4.setEnabled(z);
                        break;
                    } else {
                        v41.c0(str);
                        break;
                    }
                } else {
                    ts7Var2.dismiss();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ gc5(w61 w61Var, w61 w61Var2, ts7 ts7Var, boolean[] zArr, ule uleVar, rc5 rc5Var, boolean[] zArr2) {
        this.b = w61Var;
        this.c = w61Var2;
        this.d = ts7Var;
        this.g = zArr;
        this.e = uleVar;
        this.f = rc5Var;
        this.h = zArr2;
    }
}
