// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final /* synthetic */ class j75 implements vhc {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ o51 b;
    public final /* synthetic */ o51 c;
    public final /* synthetic */ fo7 d;
    public final /* synthetic */ atb e;
    public final /* synthetic */ t75 f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ j75(o51 o51Var, o51 o51Var2, x75 x75Var, t75 t75Var, fo7 fo7Var, atb atbVar, tg4 tg4Var) {
        this.b = o51Var;
        this.c = o51Var2;
        this.g = x75Var;
        this.f = t75Var;
        this.d = fo7Var;
        this.e = atbVar;
        this.h = tg4Var;
    }

    @Override // vhc
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = false;
        Object obj2 = this.h;
        Object obj3 = this.g;
        switch (b) {
            case 0:
                x75 x75Var = (x75) obj3;
                tg4 tg4Var = (tg4) obj2;
                Boolean bool = (Boolean) obj;
                o51 o51Var = this.b;
                o51Var.setEnabled(false);
                o51 o51Var2 = this.c;
                o51Var2.setEnabled(false);
                (bool.booleanValue() ? o51Var2 : o51Var).setLoading(true);
                boolean booleanValue = bool.booleanValue();
                fo7 fo7Var = this.d;
                atb atbVar = this.e;
                t75 t75Var = this.f;
                x75Var.e(t75Var, booleanValue, new l75(o51Var, o51Var2, fo7Var, atbVar, tg4Var, t75Var));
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
                        t75 t75Var2 = this.f;
                        o51Var3.setEnabled(!t75Var2.n && zArr2[0]);
                        if (!t75Var2.n && !t75Var2.o) {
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

    public /* synthetic */ j75(o51 o51Var, o51 o51Var2, fo7 fo7Var, boolean[] zArr, atb atbVar, t75 t75Var, boolean[] zArr2) {
        this.b = o51Var;
        this.c = o51Var2;
        this.d = fo7Var;
        this.g = zArr;
        this.e = atbVar;
        this.f = t75Var;
        this.h = zArr2;
    }
}
