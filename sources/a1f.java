// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class a1f {
    public static void a(wub wubVar, wub wubVar2, int i) {
        if (wubVar == null || wubVar2 == null || wubVar == wubVar2) {
            return;
        }
        StringBuilder sb = new StringBuilder(i);
        sb.append(wubVar.g);
        sp6 sp6Var = (sp6) wubVar.f;
        sp6 sp6Var2 = (sp6) wubVar2.f;
        while (sp6Var != sp6Var2) {
            sb.append(((wub) sp6Var).g);
            sp6 sp6Var3 = (sp6) sp6Var.f;
            sp6Var.g();
            sp6Var = sp6Var3;
        }
        wubVar.g = sb.toString();
    }

    public static void b(sp6 sp6Var, sp6 sp6Var2) {
        wub wubVar = null;
        wub wubVar2 = null;
        int i = 0;
        while (sp6Var != null) {
            if (sp6Var instanceof wub) {
                wubVar2 = (wub) sp6Var;
                if (wubVar == null) {
                    wubVar = wubVar2;
                }
                i = wubVar2.g.length() + i;
            } else {
                a(wubVar, wubVar2, i);
                wubVar = null;
                wubVar2 = null;
                i = 0;
            }
            if (sp6Var == sp6Var2) {
                break;
            } else {
                sp6Var = (sp6) sp6Var.f;
            }
        }
        a(wubVar, wubVar2, i);
    }
}
