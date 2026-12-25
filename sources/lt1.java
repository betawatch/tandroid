// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class lt1 implements hs7 {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ mt1 b;

    public lt1(mt1 mt1Var, boolean z) {
        this.b = mt1Var;
        this.a = z;
    }

    @Override // hs7
    public final void p(boolean z) {
        wx1 wx1Var = this.b.b;
        if (z) {
            TLRPC.User user = wx1Var.f;
            boolean z2 = this.a;
            if (user != null || z2) {
                qs7 messagesStorage = wx1Var.getMessagesStorage();
                messagesStorage.a.b(new sr7(messagesStorage, wx1Var.p6, new kt1((byte) 1, this, z2), (byte) 0));
                return;
            }
        }
        wx1Var.Pa(wx1Var.w4, z);
    }
}
