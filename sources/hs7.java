// default package

import java.util.HashSet;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hs7 implements fkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ls7 b;

    public /* synthetic */ hs7(ls7 ls7Var, byte b) {
        this.a = b;
        this.b = ls7Var;
    }

    @Override // fkc
    public final void a(Object obj) {
        byte b = this.a;
        ls7 ls7Var = this.b;
        switch (b) {
            case 0:
                ls7Var.f0((HashSet) obj);
                break;
            case 1:
                ls7Var.k0((String) obj);
                break;
            case 2:
                int parseInt = Integer.parseInt((String) obj);
                HashSet hashSet = ls7Var.s;
                if (!hashSet.remove(Integer.valueOf(parseInt))) {
                    hashSet.add(Integer.valueOf(parseInt));
                }
                ls7Var.d0();
                break;
            case 3:
                ls7Var.g0((String) obj);
                break;
            case 4:
                int parseInt2 = Integer.parseInt((String) obj);
                HashSet hashSet2 = ls7Var.E;
                if (!hashSet2.contains(Integer.valueOf(parseInt2)) || hashSet2.size() != 1) {
                    if (!hashSet2.remove(Integer.valueOf(parseInt2))) {
                        hashSet2.add(Integer.valueOf(parseInt2));
                    }
                    ls7Var.j0();
                    ls7Var.d0();
                    break;
                }
                break;
            default:
                ls7Var.f = true;
                ls7Var.J = ((Integer) obj).intValue();
                break;
        }
    }
}
