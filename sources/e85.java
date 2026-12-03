// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final /* synthetic */ class e85 implements qic {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ a61 b;
    public final /* synthetic */ a61 c;
    public final /* synthetic */ vo7 d;
    public final /* synthetic */ stb e;
    public final /* synthetic */ o85 f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ e85(a61 a61Var, a61 a61Var2, s85 s85Var, o85 o85Var, vo7 vo7Var, stb stbVar, ph4 ph4Var) {
        this.b = a61Var;
        this.c = a61Var2;
        this.g = s85Var;
        this.f = o85Var;
        this.d = vo7Var;
        this.e = stbVar;
        this.h = ph4Var;
    }

    @Override // qic
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = false;
        Object obj2 = this.h;
        Object obj3 = this.g;
        switch (b) {
            case 0:
                s85 s85Var = (s85) obj3;
                ph4 ph4Var = (ph4) obj2;
                Boolean bool = (Boolean) obj;
                a61 a61Var = this.b;
                a61Var.setEnabled(false);
                a61 a61Var2 = this.c;
                a61Var2.setEnabled(false);
                (bool.booleanValue() ? a61Var2 : a61Var).setLoading(true);
                boolean booleanValue = bool.booleanValue();
                vo7 vo7Var = this.d;
                stb stbVar = this.e;
                o85 o85Var = this.f;
                s85Var.e(o85Var, booleanValue, new g85(a61Var, a61Var2, vo7Var, stbVar, ph4Var, o85Var));
                break;
            default:
                boolean[] zArr = (boolean[]) obj3;
                boolean[] zArr2 = (boolean[]) obj2;
                String str = (String) obj;
                a61 a61Var3 = this.b;
                a61Var3.setLoading(false);
                a61 a61Var4 = this.c;
                a61Var4.setLoading(false);
                vo7 vo7Var2 = this.d;
                if (str != null) {
                    if (!zArr[0]) {
                        b41.d0(str, vo7Var2.E, this.e);
                        o85 o85Var2 = this.f;
                        a61Var3.setEnabled(!o85Var2.n && zArr2[0]);
                        if (!o85Var2.n && !o85Var2.o) {
                            z = true;
                        }
                        a61Var4.setEnabled(z);
                        break;
                    } else {
                        b41.c0(str);
                        break;
                    }
                } else {
                    vo7Var2.dismiss();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ e85(a61 a61Var, a61 a61Var2, vo7 vo7Var, boolean[] zArr, stb stbVar, o85 o85Var, boolean[] zArr2) {
        this.b = a61Var;
        this.c = a61Var2;
        this.d = vo7Var;
        this.g = zArr;
        this.e = stbVar;
        this.f = o85Var;
        this.h = zArr2;
    }
}
