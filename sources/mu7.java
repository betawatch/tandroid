// default package

import java.util.HashSet;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mu7 implements d8f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qu7 b;

    public /* synthetic */ mu7(qu7 qu7Var, byte b) {
        this.a = b;
        this.b = qu7Var;
    }

    @Override // d8f
    public final void a(Object obj) {
        byte b = this.a;
        qu7 qu7Var = this.b;
        switch (b) {
            case 0:
                qu7Var.n0((HashSet) obj);
                break;
            case 1:
                qu7Var.t0((String) obj);
                break;
            case 2:
                int parseInt = Integer.parseInt((String) obj);
                HashSet hashSet = qu7Var.s;
                if (!hashSet.remove(Integer.valueOf(parseInt))) {
                    hashSet.add(Integer.valueOf(parseInt));
                }
                qu7Var.l0();
                break;
            case 3:
                qu7Var.o0((String) obj);
                break;
            case 4:
                qu7Var.p0((String) obj);
                break;
            default:
                qu7Var.f = true;
                qu7Var.L = ((Integer) obj).intValue();
                break;
        }
    }
}
