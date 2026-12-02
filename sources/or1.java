// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class or1 implements gj7 {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ pr1 b;

    public or1(pr1 pr1Var, boolean z) {
        this.b = pr1Var;
        this.a = z;
    }

    @Override // gj7
    public final void i(boolean z) {
        bw1 bw1Var = this.b.b;
        if (z) {
            TLRPC.User user = bw1Var.f;
            boolean z2 = this.a;
            if (user != null || z2) {
                pj7 messagesStorage = bw1Var.getMessagesStorage();
                messagesStorage.a.c(new qi7(messagesStorage, bw1Var.l6, new nr1((byte) 1, this, z2), (byte) 0));
                return;
            }
        }
        bw1Var.Ha(bw1Var.s4, z);
    }
}
