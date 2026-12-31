// default package

import java.util.HashSet;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class lr7 implements yjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pr7 b;

    public /* synthetic */ lr7(pr7 pr7Var, byte b) {
        this.a = b;
        this.b = pr7Var;
    }

    @Override // yjf
    public final void a(Object obj) {
        byte b = this.a;
        pr7 pr7Var = this.b;
        switch (b) {
            case 0:
                pr7Var.m0((HashSet) obj);
                break;
            case 1:
                pr7Var.s0((String) obj);
                break;
            case 2:
                int parseInt = Integer.parseInt((String) obj);
                HashSet hashSet = pr7Var.s;
                if (!hashSet.remove(Integer.valueOf(parseInt))) {
                    hashSet.add(Integer.valueOf(parseInt));
                }
                pr7Var.k0();
                break;
            case 3:
                pr7Var.n0((String) obj);
                break;
            case 4:
                pr7Var.o0((String) obj);
                break;
            default:
                pr7Var.f = true;
                pr7Var.L = ((Integer) obj).intValue();
                break;
        }
    }
}
