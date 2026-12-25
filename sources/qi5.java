// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class qi5 implements vwc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ul5 b;

    public /* synthetic */ qi5(ul5 ul5Var, byte b) {
        this.a = b;
        this.b = ul5Var;
    }

    @Override // vwc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        ul5 ul5Var = this.b;
        TLRPC.Updates updates = (TLRPC.Updates) obj;
        switch (b) {
            case 0:
                if (updates != null) {
                    cq7.w1(ul5Var.m1.a).e4(updates, false);
                } else {
                    ul5Var.getClass();
                }
                cn.g3(new ji5(ul5Var, (byte) 8));
                break;
            default:
                if (updates != null) {
                    cq7.w1(ul5Var.m1.a).e4(updates, false);
                    break;
                }
                break;
        }
    }
}
