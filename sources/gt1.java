// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class gt1 implements ds7 {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ ht1 b;

    public gt1(ht1 ht1Var, boolean z) {
        this.b = ht1Var;
        this.a = z;
    }

    @Override // ds7
    public final void p(boolean z) {
        qx1 qx1Var = this.b.b;
        if (z) {
            TLRPC.User user = qx1Var.f;
            boolean z2 = this.a;
            if (user != null || z2) {
                ms7 messagesStorage = qx1Var.getMessagesStorage();
                messagesStorage.a.b(new mr7(messagesStorage, qx1Var.q6, new ft1((byte) 1, this, z2), (byte) 0));
                return;
            }
        }
        qx1Var.Sa(qx1Var.w4, z);
    }
}
