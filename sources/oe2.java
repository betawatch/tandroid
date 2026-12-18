// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oe2 implements as4 {
    public final /* synthetic */ bf2 a;

    public /* synthetic */ oe2(bf2 bf2Var) {
        this.a = bf2Var;
    }

    @Override // as4
    public final boolean run() {
        TLRPC.Message message;
        lo5 lo5Var;
        bf2 bf2Var = this.a;
        ug7 ug7Var = bf2Var.W5;
        if (ug7Var == null || (message = ug7Var.k) == null) {
            return false;
        }
        if (ug7Var.D != 29 || ((lo5Var = bf2Var.d6) != null && lo5Var.i)) {
            return (message.noforwards && !ug7.h3(message)) || bf2Var.W5.X4() || bf2Var.W5.C2();
        }
        return true;
    }
}
