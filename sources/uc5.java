// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uc5 implements vmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xf5 b;

    public /* synthetic */ uc5(xf5 xf5Var, byte b) {
        this.a = b;
        this.b = xf5Var;
    }

    @Override // vmc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        xf5 xf5Var = this.b;
        TLRPC.Updates updates = (TLRPC.Updates) obj;
        switch (b) {
            case 0:
                if (updates != null) {
                    oj7.s1(xf5Var.j1.a).Z3(updates, false);
                } else {
                    xf5Var.getClass();
                }
                bm.f3(new nc5(xf5Var, (byte) 8));
                break;
            default:
                if (updates != null) {
                    oj7.s1(xf5Var.j1.a).Z3(updates, false);
                    break;
                }
                break;
        }
    }
}
