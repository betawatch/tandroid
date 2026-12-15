// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class c1f {
    public static void a(yub yubVar, yub yubVar2, int i) {
        if (yubVar == null || yubVar2 == null || yubVar == yubVar2) {
            return;
        }
        StringBuilder sb = new StringBuilder(i);
        sb.append(yubVar.g);
        up6 up6Var = (up6) yubVar.f;
        up6 up6Var2 = (up6) yubVar2.f;
        while (up6Var != up6Var2) {
            sb.append(((yub) up6Var).g);
            up6 up6Var3 = (up6) up6Var.f;
            up6Var.g();
            up6Var = up6Var3;
        }
        yubVar.g = sb.toString();
    }

    public static void b(up6 up6Var, up6 up6Var2) {
        yub yubVar = null;
        yub yubVar2 = null;
        int i = 0;
        while (up6Var != null) {
            if (up6Var instanceof yub) {
                yubVar2 = (yub) up6Var;
                if (yubVar == null) {
                    yubVar = yubVar2;
                }
                i = yubVar2.g.length() + i;
            } else {
                a(yubVar, yubVar2, i);
                yubVar = null;
                yubVar2 = null;
                i = 0;
            }
            if (up6Var == up6Var2) {
                break;
            } else {
                up6Var = (up6) up6Var.f;
            }
        }
        a(yubVar, yubVar2, i);
    }
}
