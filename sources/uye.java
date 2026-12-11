// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class uye {
    public static void a(zsb zsbVar, zsb zsbVar2, int i) {
        if (zsbVar == null || zsbVar2 == null || zsbVar == zsbVar2) {
            return;
        }
        StringBuilder sb = new StringBuilder(i);
        sb.append(zsbVar.g);
        uo6 uo6Var = (uo6) zsbVar.f;
        uo6 uo6Var2 = (uo6) zsbVar2.f;
        while (uo6Var != uo6Var2) {
            sb.append(((zsb) uo6Var).g);
            uo6 uo6Var3 = (uo6) uo6Var.f;
            uo6Var.g();
            uo6Var = uo6Var3;
        }
        zsbVar.g = sb.toString();
    }

    public static void b(uo6 uo6Var, uo6 uo6Var2) {
        zsb zsbVar = null;
        zsb zsbVar2 = null;
        int i = 0;
        while (uo6Var != null) {
            if (uo6Var instanceof zsb) {
                zsbVar2 = (zsb) uo6Var;
                if (zsbVar == null) {
                    zsbVar = zsbVar2;
                }
                i = zsbVar2.g.length() + i;
            } else {
                a(zsbVar, zsbVar2, i);
                zsbVar = null;
                zsbVar2 = null;
                i = 0;
            }
            if (uo6Var == uo6Var2) {
                break;
            } else {
                uo6Var = (uo6) uo6Var.f;
            }
        }
        a(zsbVar, zsbVar2, i);
    }
}
