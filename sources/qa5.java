// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class qa5 implements xmc {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ o61 b;
    public final /* synthetic */ o61 c;
    public final /* synthetic */ gr7 d;
    public final /* synthetic */ yxb e;
    public final /* synthetic */ ab5 f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ qa5(o61 o61Var, o61 o61Var2, eb5 eb5Var, ab5 ab5Var, gr7 gr7Var, yxb yxbVar, oj4 oj4Var) {
        this.b = o61Var;
        this.c = o61Var2;
        this.g = eb5Var;
        this.f = ab5Var;
        this.d = gr7Var;
        this.e = yxbVar;
        this.h = oj4Var;
    }

    @Override // xmc
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = false;
        Object obj2 = this.h;
        Object obj3 = this.g;
        switch (b) {
            case 0:
                eb5 eb5Var = (eb5) obj3;
                oj4 oj4Var = (oj4) obj2;
                Boolean bool = (Boolean) obj;
                o61 o61Var = this.b;
                o61Var.setEnabled(false);
                o61 o61Var2 = this.c;
                o61Var2.setEnabled(false);
                (bool.booleanValue() ? o61Var2 : o61Var).setLoading(true);
                boolean booleanValue = bool.booleanValue();
                gr7 gr7Var = this.d;
                yxb yxbVar = this.e;
                ab5 ab5Var = this.f;
                eb5Var.e(ab5Var, booleanValue, new sa5(o61Var, o61Var2, gr7Var, yxbVar, oj4Var, ab5Var));
                break;
            default:
                boolean[] zArr = (boolean[]) obj3;
                boolean[] zArr2 = (boolean[]) obj2;
                String str = (String) obj;
                o61 o61Var3 = this.b;
                o61Var3.setLoading(false);
                o61 o61Var4 = this.c;
                o61Var4.setLoading(false);
                gr7 gr7Var2 = this.d;
                if (str != null) {
                    if (!zArr[0]) {
                        m41.d0(str, gr7Var2.E, this.e);
                        ab5 ab5Var2 = this.f;
                        o61Var3.setEnabled(!ab5Var2.n && zArr2[0]);
                        if (!ab5Var2.n && !ab5Var2.o) {
                            z = true;
                        }
                        o61Var4.setEnabled(z);
                        break;
                    } else {
                        m41.c0(str);
                        break;
                    }
                } else {
                    gr7Var2.dismiss();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ qa5(o61 o61Var, o61 o61Var2, gr7 gr7Var, boolean[] zArr, yxb yxbVar, ab5 ab5Var, boolean[] zArr2) {
        this.b = o61Var;
        this.c = o61Var2;
        this.d = gr7Var;
        this.g = zArr;
        this.e = yxbVar;
        this.f = ab5Var;
        this.h = zArr2;
    }
}
