// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class pse {
    public static void a(fnb fnbVar, fnb fnbVar2, int i) {
        if (fnbVar == null || fnbVar2 == null || fnbVar == fnbVar2) {
            return;
        }
        StringBuilder sb = new StringBuilder(i);
        sb.append(fnbVar.g);
        dk6 dk6Var = (dk6) fnbVar.f;
        dk6 dk6Var2 = (dk6) fnbVar2.f;
        while (dk6Var != dk6Var2) {
            sb.append(((fnb) dk6Var).g);
            dk6 dk6Var3 = (dk6) dk6Var.f;
            dk6Var.g();
            dk6Var = dk6Var3;
        }
        fnbVar.g = sb.toString();
    }

    public static void b(dk6 dk6Var, dk6 dk6Var2) {
        fnb fnbVar = null;
        fnb fnbVar2 = null;
        int i = 0;
        while (dk6Var != null) {
            if (dk6Var instanceof fnb) {
                fnbVar2 = (fnb) dk6Var;
                if (fnbVar == null) {
                    fnbVar = fnbVar2;
                }
                i = fnbVar2.g.length() + i;
            } else {
                a(fnbVar, fnbVar2, i);
                fnbVar = null;
                fnbVar2 = null;
                i = 0;
            }
            if (dk6Var == dk6Var2) {
                break;
            } else {
                dk6Var = (dk6) dk6Var.f;
            }
        }
        a(fnbVar, fnbVar2, i);
    }
}
