// default package

import java.util.HashSet;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class j18 implements cxc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n18 b;

    public /* synthetic */ j18(n18 n18Var, byte b) {
        this.a = b;
        this.b = n18Var;
    }

    @Override // cxc
    public final void a(Object obj) {
        byte b = this.a;
        n18 n18Var = this.b;
        switch (b) {
            case 0:
                n18Var.m0((HashSet) obj);
                break;
            case 1:
                n18Var.s0((String) obj);
                break;
            case 2:
                int parseInt = Integer.parseInt((String) obj);
                HashSet hashSet = n18Var.s;
                if (!hashSet.remove(Integer.valueOf(parseInt))) {
                    hashSet.add(Integer.valueOf(parseInt));
                }
                n18Var.k0();
                break;
            case 3:
                n18Var.n0((String) obj);
                break;
            case 4:
                n18Var.o0((String) obj);
                break;
            default:
                n18Var.f = true;
                n18Var.L = ((Integer) obj).intValue();
                break;
        }
    }
}
