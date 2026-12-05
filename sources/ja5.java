// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ja5 implements yjc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nd5 b;

    public /* synthetic */ ja5(nd5 nd5Var, byte b) {
        this.a = b;
        this.b = nd5Var;
    }

    @Override // yjc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        nd5 nd5Var = this.b;
        TLRPC.Updates updates = (TLRPC.Updates) obj;
        switch (b) {
            case 0:
                if (updates != null) {
                    kh7.s1(nd5Var.j1.a).Z3(updates, false);
                } else {
                    nd5Var.getClass();
                }
                pl.e3(new aa5(nd5Var, (byte) 8));
                break;
            default:
                if (updates != null) {
                    kh7.s1(nd5Var.j1.a).Z3(updates, false);
                    break;
                }
                break;
        }
    }
}
