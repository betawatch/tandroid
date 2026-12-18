// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nh5 implements rvc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rk5 b;

    public /* synthetic */ nh5(rk5 rk5Var, byte b) {
        this.a = b;
        this.b = rk5Var;
    }

    @Override // rvc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        rk5 rk5Var = this.b;
        TLRPC.Updates updates = (TLRPC.Updates) obj;
        switch (b) {
            case 0:
                if (updates != null) {
                    ep7.s1(rk5Var.m1.a).Z3(updates, false);
                } else {
                    rk5Var.getClass();
                }
                cm.f3(new gh5(rk5Var, (byte) 8));
                break;
            default:
                if (updates != null) {
                    ep7.s1(rk5Var.m1.a).Z3(updates, false);
                    break;
                }
                break;
        }
    }
}
