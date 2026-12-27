// default package

import java.util.HashSet;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e18 implements ege {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i18 b;

    public /* synthetic */ e18(i18 i18Var, byte b) {
        this.a = b;
        this.b = i18Var;
    }

    @Override // ege
    public final void a(Object obj) {
        byte b = this.a;
        i18 i18Var = this.b;
        switch (b) {
            case 0:
                i18Var.n0((HashSet) obj);
                break;
            case 1:
                i18Var.t0((String) obj);
                break;
            case 2:
                int parseInt = Integer.parseInt((String) obj);
                HashSet hashSet = i18Var.s;
                if (!hashSet.remove(Integer.valueOf(parseInt))) {
                    hashSet.add(Integer.valueOf(parseInt));
                }
                i18Var.l0();
                break;
            case 3:
                i18Var.o0((String) obj);
                break;
            case 4:
                i18Var.p0((String) obj);
                break;
            default:
                i18Var.f = true;
                i18Var.L = ((Integer) obj).intValue();
                break;
        }
    }
}
