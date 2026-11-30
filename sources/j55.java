// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class j55 implements gfc {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ d51 b;
    public final /* synthetic */ d51 c;
    public final /* synthetic */ dm7 d;
    public final /* synthetic */ kqb e;
    public final /* synthetic */ t55 f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ j55(d51 d51Var, d51 d51Var2, x55 x55Var, t55 t55Var, dm7 dm7Var, kqb kqbVar, of4 of4Var) {
        this.b = d51Var;
        this.c = d51Var2;
        this.g = x55Var;
        this.f = t55Var;
        this.d = dm7Var;
        this.e = kqbVar;
        this.h = of4Var;
    }

    @Override // gfc
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = false;
        Object obj2 = this.h;
        Object obj3 = this.g;
        switch (b) {
            case 0:
                x55 x55Var = (x55) obj3;
                of4 of4Var = (of4) obj2;
                Boolean bool = (Boolean) obj;
                d51 d51Var = this.b;
                d51Var.setEnabled(false);
                d51 d51Var2 = this.c;
                d51Var2.setEnabled(false);
                (bool.booleanValue() ? d51Var2 : d51Var).setLoading(true);
                boolean booleanValue = bool.booleanValue();
                dm7 dm7Var = this.d;
                kqb kqbVar = this.e;
                t55 t55Var = this.f;
                x55Var.e(t55Var, booleanValue, new l55(d51Var, d51Var2, dm7Var, kqbVar, of4Var, t55Var));
                break;
            default:
                boolean[] zArr = (boolean[]) obj3;
                boolean[] zArr2 = (boolean[]) obj2;
                String str = (String) obj;
                d51 d51Var3 = this.b;
                d51Var3.setLoading(false);
                d51 d51Var4 = this.c;
                d51Var4.setLoading(false);
                dm7 dm7Var2 = this.d;
                if (str != null) {
                    if (!zArr[0]) {
                        e31.d0(str, dm7Var2.F, this.e);
                        t55 t55Var2 = this.f;
                        d51Var3.setEnabled(!t55Var2.n && zArr2[0]);
                        if (!t55Var2.n && !t55Var2.o) {
                            z = true;
                        }
                        d51Var4.setEnabled(z);
                        break;
                    } else {
                        e31.c0(str);
                        break;
                    }
                } else {
                    dm7Var2.dismiss();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ j55(d51 d51Var, d51 d51Var2, dm7 dm7Var, boolean[] zArr, kqb kqbVar, t55 t55Var, boolean[] zArr2) {
        this.b = d51Var;
        this.c = d51Var2;
        this.d = dm7Var;
        this.g = zArr;
        this.e = kqbVar;
        this.f = t55Var;
        this.h = zArr2;
    }
}
