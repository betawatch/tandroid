// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class oa5 implements qmc {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ o61 b;
    public final /* synthetic */ o61 c;
    public final /* synthetic */ dr7 d;
    public final /* synthetic */ rxb e;
    public final /* synthetic */ ya5 f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ oa5(o61 o61Var, o61 o61Var2, cb5 cb5Var, ya5 ya5Var, dr7 dr7Var, rxb rxbVar, mj4 mj4Var) {
        this.b = o61Var;
        this.c = o61Var2;
        this.g = cb5Var;
        this.f = ya5Var;
        this.d = dr7Var;
        this.e = rxbVar;
        this.h = mj4Var;
    }

    @Override // qmc
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = false;
        Object obj2 = this.h;
        Object obj3 = this.g;
        switch (b) {
            case 0:
                cb5 cb5Var = (cb5) obj3;
                mj4 mj4Var = (mj4) obj2;
                Boolean bool = (Boolean) obj;
                o61 o61Var = this.b;
                o61Var.setEnabled(false);
                o61 o61Var2 = this.c;
                o61Var2.setEnabled(false);
                (bool.booleanValue() ? o61Var2 : o61Var).setLoading(true);
                boolean booleanValue = bool.booleanValue();
                dr7 dr7Var = this.d;
                rxb rxbVar = this.e;
                ya5 ya5Var = this.f;
                cb5Var.e(ya5Var, booleanValue, new qa5(o61Var, o61Var2, dr7Var, rxbVar, mj4Var, ya5Var));
                break;
            default:
                boolean[] zArr = (boolean[]) obj3;
                boolean[] zArr2 = (boolean[]) obj2;
                String str = (String) obj;
                o61 o61Var3 = this.b;
                o61Var3.setLoading(false);
                o61 o61Var4 = this.c;
                o61Var4.setLoading(false);
                dr7 dr7Var2 = this.d;
                if (str != null) {
                    if (!zArr[0]) {
                        m41.d0(str, dr7Var2.E, this.e);
                        ya5 ya5Var2 = this.f;
                        o61Var3.setEnabled(!ya5Var2.n && zArr2[0]);
                        if (!ya5Var2.n && !ya5Var2.o) {
                            z = true;
                        }
                        o61Var4.setEnabled(z);
                        break;
                    } else {
                        m41.c0(str);
                        break;
                    }
                } else {
                    dr7Var2.dismiss();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ oa5(o61 o61Var, o61 o61Var2, dr7 dr7Var, boolean[] zArr, rxb rxbVar, ya5 ya5Var, boolean[] zArr2) {
        this.b = o61Var;
        this.c = o61Var2;
        this.d = dr7Var;
        this.g = zArr;
        this.e = rxbVar;
        this.f = ya5Var;
        this.h = zArr2;
    }
}
