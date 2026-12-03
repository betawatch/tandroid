// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
