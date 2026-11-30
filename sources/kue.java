// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class kue {
    public static void a(nob nobVar, nob nobVar2, int i) {
        if (nobVar == null || nobVar2 == null || nobVar == nobVar2) {
            return;
        }
        StringBuilder sb = new StringBuilder(i);
        sb.append(nobVar.g);
        hl6 hl6Var = (hl6) nobVar.f;
        hl6 hl6Var2 = (hl6) nobVar2.f;
        while (hl6Var != hl6Var2) {
            sb.append(((nob) hl6Var).g);
            hl6 hl6Var3 = (hl6) hl6Var.f;
            hl6Var.g();
            hl6Var = hl6Var3;
        }
        nobVar.g = sb.toString();
    }

    public static void b(hl6 hl6Var, hl6 hl6Var2) {
        nob nobVar = null;
        nob nobVar2 = null;
        int i = 0;
        while (hl6Var != null) {
            if (hl6Var instanceof nob) {
                nobVar2 = (nob) hl6Var;
                if (nobVar == null) {
                    nobVar = nobVar2;
                }
                i = nobVar2.g.length() + i;
            } else {
                a(nobVar, nobVar2, i);
                nobVar = null;
                nobVar2 = null;
                i = 0;
            }
            if (hl6Var == hl6Var2) {
                break;
            } else {
                hl6Var = (hl6) hl6Var.f;
            }
        }
        a(nobVar, nobVar2, i);
    }
}
