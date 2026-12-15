// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sc5 implements smc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vf5 b;

    public /* synthetic */ sc5(vf5 vf5Var, byte b) {
        this.a = b;
        this.b = vf5Var;
    }

    @Override // smc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        vf5 vf5Var = this.b;
        TLRPC.Updates updates = (TLRPC.Updates) obj;
        switch (b) {
            case 0:
                if (updates != null) {
                    mj7.s1(vf5Var.j1.a).Z3(updates, false);
                } else {
                    vf5Var.getClass();
                }
                bm.f3(new lc5(vf5Var, (byte) 8));
                break;
            default:
                if (updates != null) {
                    mj7.s1(vf5Var.j1.a).Z3(updates, false);
                    break;
                }
                break;
        }
    }
}
