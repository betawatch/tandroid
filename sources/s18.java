// default package

import java.util.HashSet;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s18 implements qhe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w18 b;

    public /* synthetic */ s18(w18 w18Var, byte b) {
        this.a = b;
        this.b = w18Var;
    }

    @Override // qhe
    public final void a(Object obj) {
        byte b = this.a;
        w18 w18Var = this.b;
        switch (b) {
            case 0:
                w18Var.n0((HashSet) obj);
                break;
            case 1:
                w18Var.t0((String) obj);
                break;
            case 2:
                int parseInt = Integer.parseInt((String) obj);
                HashSet hashSet = w18Var.s;
                if (!hashSet.remove(Integer.valueOf(parseInt))) {
                    hashSet.add(Integer.valueOf(parseInt));
                }
                w18Var.l0();
                break;
            case 3:
                w18Var.o0((String) obj);
                break;
            case 4:
                w18Var.p0((String) obj);
                break;
            default:
                w18Var.f = true;
                w18Var.L = ((Integer) obj).intValue();
                break;
        }
    }
}
