// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ua5 implements cnc {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ o61 b;
    public final /* synthetic */ o61 c;
    public final /* synthetic */ jr7 d;
    public final /* synthetic */ cyb e;
    public final /* synthetic */ eb5 f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ ua5(o61 o61Var, o61 o61Var2, ib5 ib5Var, eb5 eb5Var, jr7 jr7Var, cyb cybVar, pj4 pj4Var) {
        this.b = o61Var;
        this.c = o61Var2;
        this.g = ib5Var;
        this.f = eb5Var;
        this.d = jr7Var;
        this.e = cybVar;
        this.h = pj4Var;
    }

    @Override // cnc
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = false;
        Object obj2 = this.h;
        Object obj3 = this.g;
        switch (b) {
            case 0:
                ib5 ib5Var = (ib5) obj3;
                pj4 pj4Var = (pj4) obj2;
                Boolean bool = (Boolean) obj;
                o61 o61Var = this.b;
                o61Var.setEnabled(false);
                o61 o61Var2 = this.c;
                o61Var2.setEnabled(false);
                (bool.booleanValue() ? o61Var2 : o61Var).setLoading(true);
                boolean booleanValue = bool.booleanValue();
                jr7 jr7Var = this.d;
                cyb cybVar = this.e;
                eb5 eb5Var = this.f;
                ib5Var.e(eb5Var, booleanValue, new wa5(o61Var, o61Var2, jr7Var, cybVar, pj4Var, eb5Var));
                break;
            default:
                boolean[] zArr = (boolean[]) obj3;
                boolean[] zArr2 = (boolean[]) obj2;
                String str = (String) obj;
                o61 o61Var3 = this.b;
                o61Var3.setLoading(false);
                o61 o61Var4 = this.c;
                o61Var4.setLoading(false);
                jr7 jr7Var2 = this.d;
                if (str != null) {
                    if (!zArr[0]) {
                        m41.d0(str, jr7Var2.E, this.e);
                        eb5 eb5Var2 = this.f;
                        o61Var3.setEnabled(!eb5Var2.n && zArr2[0]);
                        if (!eb5Var2.n && !eb5Var2.o) {
                            z = true;
                        }
                        o61Var4.setEnabled(z);
                        break;
                    } else {
                        m41.c0(str);
                        break;
                    }
                } else {
                    jr7Var2.dismiss();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ ua5(o61 o61Var, o61 o61Var2, jr7 jr7Var, boolean[] zArr, cyb cybVar, eb5 eb5Var, boolean[] zArr2) {
        this.b = o61Var;
        this.c = o61Var2;
        this.d = jr7Var;
        this.g = zArr;
        this.e = cybVar;
        this.f = eb5Var;
        this.h = zArr2;
    }
}
