// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ub5 implements zkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xe5 b;

    public /* synthetic */ ub5(xe5 xe5Var, byte b) {
        this.a = b;
        this.b = xe5Var;
    }

    @Override // zkc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        xe5 xe5Var = this.b;
        TLRPC.Updates updates = (TLRPC.Updates) obj;
        switch (b) {
            case 0:
                if (updates != null) {
                    xi7.s1(xe5Var.j1.a).Z3(updates, false);
                } else {
                    xe5Var.getClass();
                }
                bm.f3(new lb5(xe5Var, (byte) 8));
                break;
            default:
                if (updates != null) {
                    xi7.s1(xe5Var.j1.a).Z3(updates, false);
                    break;
                }
                break;
        }
    }
}
