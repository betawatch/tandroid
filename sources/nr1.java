// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class nr1 implements fh7 {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ or1 b;

    public nr1(or1 or1Var, boolean z) {
        this.b = or1Var;
        this.a = z;
    }

    @Override // fh7
    public final void A(boolean z) {
        zv1 zv1Var = this.b.b;
        if (z) {
            TLRPC.User user = zv1Var.f;
            boolean z2 = this.a;
            if (user != null || z2) {
                nh7 messagesStorage = zv1Var.getMessagesStorage();
                messagesStorage.a.c(new og7(messagesStorage, zv1Var.l6, new mr1((byte) 1, this, z2), (byte) 0));
                return;
            }
        }
        zv1Var.Ia(zv1Var.s4, z);
    }
}
