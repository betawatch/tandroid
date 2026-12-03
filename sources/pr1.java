// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class pr1 implements gj7 {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ qr1 b;

    public pr1(qr1 qr1Var, boolean z) {
        this.b = qr1Var;
        this.a = z;
    }

    @Override // gj7
    public final void i(boolean z) {
        cw1 cw1Var = this.b.b;
        if (z) {
            TLRPC.User user = cw1Var.f;
            boolean z2 = this.a;
            if (user != null || z2) {
                pj7 messagesStorage = cw1Var.getMessagesStorage();
                messagesStorage.a.b(new qi7(messagesStorage, cw1Var.l6, new or1((byte) 1, this, z2), (byte) 0));
                return;
            }
        }
        cw1Var.Ha(cw1Var.s4, z);
    }
}
