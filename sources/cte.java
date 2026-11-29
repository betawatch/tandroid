// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class cte {
    public static void a(rnb rnbVar, rnb rnbVar2, int i) {
        if (rnbVar == null || rnbVar2 == null || rnbVar == rnbVar2) {
            return;
        }
        StringBuilder sb = new StringBuilder(i);
        sb.append(rnbVar.g);
        yk6 yk6Var = (yk6) rnbVar.f;
        yk6 yk6Var2 = (yk6) rnbVar2.f;
        while (yk6Var != yk6Var2) {
            sb.append(((rnb) yk6Var).g);
            yk6 yk6Var3 = (yk6) yk6Var.f;
            yk6Var.g();
            yk6Var = yk6Var3;
        }
        rnbVar.g = sb.toString();
    }

    public static void b(yk6 yk6Var, yk6 yk6Var2) {
        rnb rnbVar = null;
        rnb rnbVar2 = null;
        int i = 0;
        while (yk6Var != null) {
            if (yk6Var instanceof rnb) {
                rnbVar2 = (rnb) yk6Var;
                if (rnbVar == null) {
                    rnbVar = rnbVar2;
                }
                i = rnbVar2.g.length() + i;
            } else {
                a(rnbVar, rnbVar2, i);
                rnbVar = null;
                rnbVar2 = null;
                i = 0;
            }
            if (yk6Var == yk6Var2) {
                break;
            } else {
                yk6Var = (yk6) yk6Var.f;
            }
        }
        a(rnbVar, rnbVar2, i);
    }
}
