// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class a1i {
    public static void a(ure ureVar, ure ureVar2, int i) {
        if (ureVar == null || ureVar2 == null || ureVar == ureVar2) {
            return;
        }
        StringBuilder sb = new StringBuilder(i);
        sb.append(ureVar.g);
        wk6 wk6Var = (wk6) ureVar.f;
        wk6 wk6Var2 = (wk6) ureVar2.f;
        while (wk6Var != wk6Var2) {
            sb.append(((ure) wk6Var).g);
            wk6 wk6Var3 = (wk6) wk6Var.f;
            wk6Var.g();
            wk6Var = wk6Var3;
        }
        ureVar.g = sb.toString();
    }

    public static void b(wk6 wk6Var, wk6 wk6Var2) {
        ure ureVar = null;
        ure ureVar2 = null;
        int i = 0;
        while (wk6Var != null) {
            if (wk6Var instanceof ure) {
                ureVar2 = (ure) wk6Var;
                if (ureVar == null) {
                    ureVar = ureVar2;
                }
                i = ureVar2.g.length() + i;
            } else {
                a(ureVar, ureVar2, i);
                ureVar = null;
                ureVar2 = null;
                i = 0;
            }
            if (wk6Var == wk6Var2) {
                break;
            } else {
                wk6Var = (wk6) wk6Var.f;
            }
        }
        a(ureVar, ureVar2, i);
    }
}
