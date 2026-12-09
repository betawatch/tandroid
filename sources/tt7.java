// default package

import java.util.HashSet;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tt7 implements glc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xt7 b;

    public /* synthetic */ tt7(xt7 xt7Var, byte b) {
        this.a = b;
        this.b = xt7Var;
    }

    @Override // glc
    public final void a(Object obj) {
        byte b = this.a;
        xt7 xt7Var = this.b;
        switch (b) {
            case 0:
                xt7Var.f0((HashSet) obj);
                break;
            case 1:
                xt7Var.l0((String) obj);
                break;
            case 2:
                int parseInt = Integer.parseInt((String) obj);
                HashSet hashSet = xt7Var.s;
                if (!hashSet.remove(Integer.valueOf(parseInt))) {
                    hashSet.add(Integer.valueOf(parseInt));
                }
                xt7Var.d0();
                break;
            case 3:
                xt7Var.g0((String) obj);
                break;
            case 4:
                xt7Var.h0((String) obj);
                break;
            default:
                xt7Var.f = true;
                xt7Var.I = ((Integer) obj).intValue();
                break;
        }
    }
}
