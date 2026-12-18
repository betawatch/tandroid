// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class qbf {
    public static void a(z2c z2cVar, z2c z2cVar2, int i) {
        if (z2cVar == null || z2cVar2 == null || z2cVar == z2cVar2) {
            return;
        }
        StringBuilder sb = new StringBuilder(i);
        sb.append(z2cVar.g);
        bv6 bv6Var = (bv6) z2cVar.f;
        bv6 bv6Var2 = (bv6) z2cVar2.f;
        while (bv6Var != bv6Var2) {
            sb.append(((z2c) bv6Var).g);
            bv6 bv6Var3 = (bv6) bv6Var.f;
            bv6Var.g();
            bv6Var = bv6Var3;
        }
        z2cVar.g = sb.toString();
    }

    public static void b(bv6 bv6Var, bv6 bv6Var2) {
        z2c z2cVar = null;
        z2c z2cVar2 = null;
        int i = 0;
        while (bv6Var != null) {
            if (bv6Var instanceof z2c) {
                z2cVar2 = (z2c) bv6Var;
                if (z2cVar == null) {
                    z2cVar = z2cVar2;
                }
                i = z2cVar2.g.length() + i;
            } else {
                a(z2cVar, z2cVar2, i);
                z2cVar = null;
                z2cVar2 = null;
                i = 0;
            }
            if (bv6Var == bv6Var2) {
                break;
            } else {
                bv6Var = (bv6) bv6Var.f;
            }
        }
        a(z2cVar, z2cVar2, i);
    }
}
