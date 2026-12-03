// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class nwe {
    public static void a(nqb nqbVar, nqb nqbVar2, int i) {
        if (nqbVar == null || nqbVar2 == null || nqbVar == nqbVar2) {
            return;
        }
        StringBuilder sb = new StringBuilder(i);
        sb.append(nqbVar.g);
        xm6 xm6Var = (xm6) nqbVar.f;
        xm6 xm6Var2 = (xm6) nqbVar2.f;
        while (xm6Var != xm6Var2) {
            sb.append(((nqb) xm6Var).g);
            xm6 xm6Var3 = (xm6) xm6Var.f;
            xm6Var.g();
            xm6Var = xm6Var3;
        }
        nqbVar.g = sb.toString();
    }

    public static void b(xm6 xm6Var, xm6 xm6Var2) {
        nqb nqbVar = null;
        nqb nqbVar2 = null;
        int i = 0;
        while (xm6Var != null) {
            if (xm6Var instanceof nqb) {
                nqbVar2 = (nqb) xm6Var;
                if (nqbVar == null) {
                    nqbVar = nqbVar2;
                }
                i = nqbVar2.g.length() + i;
            } else {
                a(nqbVar, nqbVar2, i);
                nqbVar = null;
                nqbVar2 = null;
                i = 0;
            }
            if (xm6Var == xm6Var2) {
                break;
            } else {
                xm6Var = (xm6) xm6Var.f;
            }
        }
        a(nqbVar, nqbVar2, i);
    }
}
