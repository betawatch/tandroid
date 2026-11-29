// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class e65 implements rfc {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ c61 b;
    public final /* synthetic */ c61 c;
    public final /* synthetic */ ym7 d;
    public final /* synthetic */ wqb e;
    public final /* synthetic */ o65 f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ e65(c61 c61Var, c61 c61Var2, s65 s65Var, o65 o65Var, ym7 ym7Var, wqb wqbVar, wf4 wf4Var) {
        this.b = c61Var;
        this.c = c61Var2;
        this.g = s65Var;
        this.f = o65Var;
        this.d = ym7Var;
        this.e = wqbVar;
        this.h = wf4Var;
    }

    @Override // rfc
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = false;
        Object obj2 = this.h;
        Object obj3 = this.g;
        switch (b) {
            case 0:
                s65 s65Var = (s65) obj3;
                wf4 wf4Var = (wf4) obj2;
                Boolean bool = (Boolean) obj;
                c61 c61Var = this.b;
                c61Var.setEnabled(false);
                c61 c61Var2 = this.c;
                c61Var2.setEnabled(false);
                (bool.booleanValue() ? c61Var2 : c61Var).setLoading(true);
                boolean booleanValue = bool.booleanValue();
                ym7 ym7Var = this.d;
                wqb wqbVar = this.e;
                o65 o65Var = this.f;
                s65Var.e(o65Var, booleanValue, new g65(c61Var, c61Var2, ym7Var, wqbVar, wf4Var, o65Var));
                break;
            default:
                boolean[] zArr = (boolean[]) obj3;
                boolean[] zArr2 = (boolean[]) obj2;
                String str = (String) obj;
                c61 c61Var3 = this.b;
                c61Var3.setLoading(false);
                c61 c61Var4 = this.c;
                c61Var4.setLoading(false);
                ym7 ym7Var2 = this.d;
                if (str != null) {
                    if (!zArr[0]) {
                        d41.d0(str, ym7Var2.F, this.e);
                        o65 o65Var2 = this.f;
                        c61Var3.setEnabled(!o65Var2.n && zArr2[0]);
                        if (!o65Var2.n && !o65Var2.o) {
                            z = true;
                        }
                        c61Var4.setEnabled(z);
                        break;
                    } else {
                        d41.c0(str);
                        break;
                    }
                } else {
                    ym7Var2.dismiss();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ e65(c61 c61Var, c61 c61Var2, ym7 ym7Var, boolean[] zArr, wqb wqbVar, o65 o65Var, boolean[] zArr2) {
        this.b = c61Var;
        this.c = c61Var2;
        this.d = ym7Var;
        this.g = zArr;
        this.e = wqbVar;
        this.f = o65Var;
        this.h = zArr2;
    }
}
