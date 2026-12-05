// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class or1 implements rj7 {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ pr1 b;

    public or1(pr1 pr1Var, boolean z) {
        this.b = pr1Var;
        this.a = z;
    }

    @Override // rj7
    public final void g(boolean z) {
        bw1 bw1Var = this.b.b;
        if (z) {
            TLRPC.User user = bw1Var.f;
            boolean z2 = this.a;
            if (user != null || z2) {
                ak7 messagesStorage = bw1Var.getMessagesStorage();
                messagesStorage.a.b(new aj7(messagesStorage, bw1Var.l6, new nr1((byte) 1, this, z2), (byte) 0));
                return;
            }
        }
        bw1Var.Ha(bw1Var.s4, z);
    }
}
