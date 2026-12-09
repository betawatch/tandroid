// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class dze {
    public static void a(etb etbVar, etb etbVar2, int i) {
        if (etbVar == null || etbVar2 == null || etbVar == etbVar2) {
            return;
        }
        StringBuilder sb = new StringBuilder(i);
        sb.append(etbVar.g);
        vo6 vo6Var = (vo6) etbVar.f;
        vo6 vo6Var2 = (vo6) etbVar2.f;
        while (vo6Var != vo6Var2) {
            sb.append(((etb) vo6Var).g);
            vo6 vo6Var3 = (vo6) vo6Var.f;
            vo6Var.g();
            vo6Var = vo6Var3;
        }
        etbVar.g = sb.toString();
    }

    public static void b(vo6 vo6Var, vo6 vo6Var2) {
        etb etbVar = null;
        etb etbVar2 = null;
        int i = 0;
        while (vo6Var != null) {
            if (vo6Var instanceof etb) {
                etbVar2 = (etb) vo6Var;
                if (etbVar == null) {
                    etbVar = etbVar2;
                }
                i = etbVar2.g.length() + i;
            } else {
                a(etbVar, etbVar2, i);
                etbVar = null;
                etbVar2 = null;
                i = 0;
            }
            if (vo6Var == vo6Var2) {
                break;
            } else {
                vo6Var = (vo6) vo6Var.f;
            }
        }
        a(etbVar, etbVar2, i);
    }
}
