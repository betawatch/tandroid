// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class kxg {
    public static void a(fod fodVar, fod fodVar2, int i) {
        if (fodVar == null || fodVar2 == null || fodVar == fodVar2) {
            return;
        }
        StringBuilder sb = new StringBuilder(i);
        sb.append(fodVar.g);
        ew6 ew6Var = (ew6) fodVar.f;
        ew6 ew6Var2 = (ew6) fodVar2.f;
        while (ew6Var != ew6Var2) {
            sb.append(((fod) ew6Var).g);
            ew6 ew6Var3 = (ew6) ew6Var.f;
            ew6Var.g();
            ew6Var = ew6Var3;
        }
        fodVar.g = sb.toString();
    }

    public static void b(ew6 ew6Var, ew6 ew6Var2) {
        fod fodVar = null;
        fod fodVar2 = null;
        int i = 0;
        while (ew6Var != null) {
            if (ew6Var instanceof fod) {
                fodVar2 = (fod) ew6Var;
                if (fodVar == null) {
                    fodVar = fodVar2;
                }
                i = fodVar2.g.length() + i;
            } else {
                a(fodVar, fodVar2, i);
                fodVar = null;
                fodVar2 = null;
                i = 0;
            }
            if (ew6Var == ew6Var2) {
                break;
            } else {
                ew6Var = (ew6) ew6Var.f;
            }
        }
        a(fodVar, fodVar2, i);
    }
}
