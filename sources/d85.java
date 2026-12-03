// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class d85 implements pic {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ a61 b;
    public final /* synthetic */ a61 c;
    public final /* synthetic */ uo7 d;
    public final /* synthetic */ rtb e;
    public final /* synthetic */ n85 f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ d85(a61 a61Var, a61 a61Var2, r85 r85Var, n85 n85Var, uo7 uo7Var, rtb rtbVar, oh4 oh4Var) {
        this.b = a61Var;
        this.c = a61Var2;
        this.g = r85Var;
        this.f = n85Var;
        this.d = uo7Var;
        this.e = rtbVar;
        this.h = oh4Var;
    }

    @Override // pic
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = false;
        Object obj2 = this.h;
        Object obj3 = this.g;
        switch (b) {
            case 0:
                r85 r85Var = (r85) obj3;
                oh4 oh4Var = (oh4) obj2;
                Boolean bool = (Boolean) obj;
                a61 a61Var = this.b;
                a61Var.setEnabled(false);
                a61 a61Var2 = this.c;
                a61Var2.setEnabled(false);
                (bool.booleanValue() ? a61Var2 : a61Var).setLoading(true);
                boolean booleanValue = bool.booleanValue();
                uo7 uo7Var = this.d;
                rtb rtbVar = this.e;
                n85 n85Var = this.f;
                r85Var.e(n85Var, booleanValue, new f85(a61Var, a61Var2, uo7Var, rtbVar, oh4Var, n85Var));
                break;
            default:
                boolean[] zArr = (boolean[]) obj3;
                boolean[] zArr2 = (boolean[]) obj2;
                String str = (String) obj;
                a61 a61Var3 = this.b;
                a61Var3.setLoading(false);
                a61 a61Var4 = this.c;
                a61Var4.setLoading(false);
                uo7 uo7Var2 = this.d;
                if (str != null) {
                    if (!zArr[0]) {
                        b41.d0(str, uo7Var2.E, this.e);
                        n85 n85Var2 = this.f;
                        a61Var3.setEnabled(!n85Var2.n && zArr2[0]);
                        if (!n85Var2.n && !n85Var2.o) {
                            z = true;
                        }
                        a61Var4.setEnabled(z);
                        break;
                    } else {
                        b41.c0(str);
                        break;
                    }
                } else {
                    uo7Var2.dismiss();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ d85(a61 a61Var, a61 a61Var2, uo7 uo7Var, boolean[] zArr, rtb rtbVar, n85 n85Var, boolean[] zArr2) {
        this.b = a61Var;
        this.c = a61Var2;
        this.d = uo7Var;
        this.g = zArr;
        this.e = rtbVar;
        this.f = n85Var;
        this.h = zArr2;
    }
}
