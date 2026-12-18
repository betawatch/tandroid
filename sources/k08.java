// default package

import java.util.HashSet;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k08 implements yvc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o08 b;

    public /* synthetic */ k08(o08 o08Var, byte b) {
        this.a = b;
        this.b = o08Var;
    }

    @Override // yvc
    public final void a(Object obj) {
        byte b = this.a;
        o08 o08Var = this.b;
        switch (b) {
            case 0:
                o08Var.m0((HashSet) obj);
                break;
            case 1:
                o08Var.s0((String) obj);
                break;
            case 2:
                int parseInt = Integer.parseInt((String) obj);
                HashSet hashSet = o08Var.s;
                if (!hashSet.remove(Integer.valueOf(parseInt))) {
                    hashSet.add(Integer.valueOf(parseInt));
                }
                o08Var.k0();
                break;
            case 3:
                o08Var.n0((String) obj);
                break;
            case 4:
                o08Var.o0((String) obj);
                break;
            default:
                o08Var.f = true;
                o08Var.L = ((Integer) obj).intValue();
                break;
        }
    }
}
