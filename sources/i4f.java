// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public abstract class i4f {
    public static void a(exb exbVar, exb exbVar2, int i) {
        if (exbVar == null || exbVar2 == null || exbVar == exbVar2) {
            return;
        }
        StringBuilder sb = new StringBuilder(i);
        sb.append(exbVar.g);
        jq6 jq6Var = (jq6) exbVar.f;
        jq6 jq6Var2 = (jq6) exbVar2.f;
        while (jq6Var != jq6Var2) {
            sb.append(((exb) jq6Var).g);
            jq6 jq6Var3 = (jq6) jq6Var.f;
            jq6Var.g();
            jq6Var = jq6Var3;
        }
        exbVar.g = sb.toString();
    }

    public static void b(jq6 jq6Var, jq6 jq6Var2) {
        exb exbVar = null;
        exb exbVar2 = null;
        int i = 0;
        while (jq6Var != null) {
            if (jq6Var instanceof exb) {
                exbVar2 = (exb) jq6Var;
                if (exbVar == null) {
                    exbVar = exbVar2;
                }
                i = exbVar2.g.length() + i;
            } else {
                a(exbVar, exbVar2, i);
                exbVar = null;
                exbVar2 = null;
                i = 0;
            }
            if (jq6Var == jq6Var2) {
                break;
            } else {
                jq6Var = (jq6) jq6Var.f;
            }
        }
        a(exbVar, exbVar2, i);
    }
}
