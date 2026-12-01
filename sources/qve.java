// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public abstract class qve {
    public static void a(vpb vpbVar, vpb vpbVar2, int i) {
        if (vpbVar == null || vpbVar2 == null || vpbVar == vpbVar2) {
            return;
        }
        StringBuilder sb = new StringBuilder(i);
        sb.append(vpbVar.g);
        em6 em6Var = (em6) vpbVar.f;
        em6 em6Var2 = (em6) vpbVar2.f;
        while (em6Var != em6Var2) {
            sb.append(((vpb) em6Var).g);
            em6 em6Var3 = (em6) em6Var.f;
            em6Var.g();
            em6Var = em6Var3;
        }
        vpbVar.g = sb.toString();
    }

    public static void b(em6 em6Var, em6 em6Var2) {
        vpb vpbVar = null;
        vpb vpbVar2 = null;
        int i = 0;
        while (em6Var != null) {
            if (em6Var instanceof vpb) {
                vpbVar2 = (vpb) em6Var;
                if (vpbVar == null) {
                    vpbVar = vpbVar2;
                }
                i = vpbVar2.g.length() + i;
            } else {
                a(vpbVar, vpbVar2, i);
                vpbVar = null;
                vpbVar2 = null;
                i = 0;
            }
            if (em6Var == em6Var2) {
                break;
            } else {
                em6Var = (em6) em6Var.f;
            }
        }
        a(vpbVar, vpbVar2, i);
    }
}
