// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class hoh {
    public static void a(rfe rfeVar, rfe rfeVar2, int i) {
        if (rfeVar == null || rfeVar2 == null || rfeVar == rfeVar2) {
            return;
        }
        StringBuilder sb = new StringBuilder(i);
        sb.append(rfeVar.g);
        wp6 wp6Var = (wp6) rfeVar.f;
        wp6 wp6Var2 = (wp6) rfeVar2.f;
        while (wp6Var != wp6Var2) {
            sb.append(((rfe) wp6Var).g);
            wp6 wp6Var3 = (wp6) wp6Var.f;
            wp6Var.g();
            wp6Var = wp6Var3;
        }
        rfeVar.g = sb.toString();
    }

    public static void b(wp6 wp6Var, wp6 wp6Var2) {
        rfe rfeVar = null;
        rfe rfeVar2 = null;
        int i = 0;
        while (wp6Var != null) {
            if (wp6Var instanceof rfe) {
                rfeVar2 = (rfe) wp6Var;
                if (rfeVar == null) {
                    rfeVar = rfeVar2;
                }
                i = rfeVar2.g.length() + i;
            } else {
                a(rfeVar, rfeVar2, i);
                rfeVar = null;
                rfeVar2 = null;
                i = 0;
            }
            if (wp6Var == wp6Var2) {
                break;
            } else {
                wp6Var = (wp6) wp6Var.f;
            }
        }
        a(rfeVar, rfeVar2, i);
    }
}
