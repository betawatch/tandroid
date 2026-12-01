// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class k75 implements shc {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ o51 b;
    public final /* synthetic */ o51 c;
    public final /* synthetic */ fo7 d;
    public final /* synthetic */ ysb e;
    public final /* synthetic */ u75 f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ k75(o51 o51Var, o51 o51Var2, y75 y75Var, u75 u75Var, fo7 fo7Var, ysb ysbVar, ug4 ug4Var) {
        this.b = o51Var;
        this.c = o51Var2;
        this.g = y75Var;
        this.f = u75Var;
        this.d = fo7Var;
        this.e = ysbVar;
        this.h = ug4Var;
    }

    @Override // shc
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = false;
        Object obj2 = this.h;
        Object obj3 = this.g;
        switch (b) {
            case 0:
                y75 y75Var = (y75) obj3;
                ug4 ug4Var = (ug4) obj2;
                Boolean bool = (Boolean) obj;
                o51 o51Var = this.b;
                o51Var.setEnabled(false);
                o51 o51Var2 = this.c;
                o51Var2.setEnabled(false);
                (bool.booleanValue() ? o51Var2 : o51Var).setLoading(true);
                boolean booleanValue = bool.booleanValue();
                fo7 fo7Var = this.d;
                ysb ysbVar = this.e;
                u75 u75Var = this.f;
                y75Var.e(u75Var, booleanValue, new m75(o51Var, o51Var2, fo7Var, ysbVar, ug4Var, u75Var));
                break;
            default:
                boolean[] zArr = (boolean[]) obj3;
                boolean[] zArr2 = (boolean[]) obj2;
                String str = (String) obj;
                o51 o51Var3 = this.b;
                o51Var3.setLoading(false);
                o51 o51Var4 = this.c;
                o51Var4.setLoading(false);
                fo7 fo7Var2 = this.d;
                if (str != null) {
                    if (!zArr[0]) {
                        p31.d0(str, fo7Var2.E, this.e);
                        u75 u75Var2 = this.f;
                        o51Var3.setEnabled(!u75Var2.n && zArr2[0]);
                        if (!u75Var2.n && !u75Var2.o) {
                            z = true;
                        }
                        o51Var4.setEnabled(z);
                        break;
                    } else {
                        p31.c0(str);
                        break;
                    }
                } else {
                    fo7Var2.dismiss();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ k75(o51 o51Var, o51 o51Var2, fo7 fo7Var, boolean[] zArr, ysb ysbVar, u75 u75Var, boolean[] zArr2) {
        this.b = o51Var;
        this.c = o51Var2;
        this.d = fo7Var;
        this.g = zArr;
        this.e = ysbVar;
        this.f = u75Var;
        this.h = zArr2;
    }
}
