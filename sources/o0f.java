// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class o0f {
    public static void a(nub nubVar, nub nubVar2, int i) {
        if (nubVar == null || nubVar2 == null || nubVar == nubVar2) {
            return;
        }
        StringBuilder sb = new StringBuilder(i);
        sb.append(nubVar.g);
        pp6 pp6Var = (pp6) nubVar.f;
        pp6 pp6Var2 = (pp6) nubVar2.f;
        while (pp6Var != pp6Var2) {
            sb.append(((nub) pp6Var).g);
            pp6 pp6Var3 = (pp6) pp6Var.f;
            pp6Var.g();
            pp6Var = pp6Var3;
        }
        nubVar.g = sb.toString();
    }

    public static void b(pp6 pp6Var, pp6 pp6Var2) {
        nub nubVar = null;
        nub nubVar2 = null;
        int i = 0;
        while (pp6Var != null) {
            if (pp6Var instanceof nub) {
                nubVar2 = (nub) pp6Var;
                if (nubVar == null) {
                    nubVar = nubVar2;
                }
                i = nubVar2.g.length() + i;
            } else {
                a(nubVar, nubVar2, i);
                nubVar = null;
                nubVar2 = null;
                i = 0;
            }
            if (pp6Var == pp6Var2) {
                break;
            } else {
                pp6Var = (pp6) pp6Var.f;
            }
        }
        a(nubVar, nubVar2, i);
    }
}
