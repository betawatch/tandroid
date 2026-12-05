// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class eye {
    public static void a(bsb bsbVar, bsb bsbVar2, int i) {
        if (bsbVar == null || bsbVar2 == null || bsbVar == bsbVar2) {
            return;
        }
        StringBuilder sb = new StringBuilder(i);
        sb.append(bsbVar.g);
        jn6 jn6Var = (jn6) bsbVar.f;
        jn6 jn6Var2 = (jn6) bsbVar2.f;
        while (jn6Var != jn6Var2) {
            sb.append(((bsb) jn6Var).g);
            jn6 jn6Var3 = (jn6) jn6Var.f;
            jn6Var.g();
            jn6Var = jn6Var3;
        }
        bsbVar.g = sb.toString();
    }

    public static void b(jn6 jn6Var, jn6 jn6Var2) {
        bsb bsbVar = null;
        bsb bsbVar2 = null;
        int i = 0;
        while (jn6Var != null) {
            if (jn6Var instanceof bsb) {
                bsbVar2 = (bsb) jn6Var;
                if (bsbVar == null) {
                    bsbVar = bsbVar2;
                }
                i = bsbVar2.g.length() + i;
            } else {
                a(bsbVar, bsbVar2, i);
                bsbVar = null;
                bsbVar2 = null;
                i = 0;
            }
            if (jn6Var == jn6Var2) {
                break;
            } else {
                jn6Var = (jn6) jn6Var.f;
            }
        }
        a(bsbVar, bsbVar2, i);
    }
}
