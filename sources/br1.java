// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class br1 implements ni7 {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ cr1 b;

    public br1(cr1 cr1Var, boolean z) {
        this.b = cr1Var;
        this.a = z;
    }

    @Override // ni7
    public final void i(boolean z) {
        ov1 ov1Var = this.b.b;
        if (z) {
            TLRPC.User user = ov1Var.f;
            boolean z2 = this.a;
            if (user != null || z2) {
                vi7 messagesStorage = ov1Var.getMessagesStorage();
                messagesStorage.a.c(new wh7(messagesStorage, ov1Var.l6, new ar1((byte) 1, this, z2), (byte) 0));
                return;
            }
        }
        ov1Var.Ga(ov1Var.s4, z);
    }
}
