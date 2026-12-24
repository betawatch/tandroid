// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class pr1 implements vm7 {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ qr1 b;

    public pr1(qr1 qr1Var, boolean z) {
        this.b = qr1Var;
        this.a = z;
    }

    @Override // vm7
    public final void p(boolean z) {
        zv1 zv1Var = this.b.b;
        if (z) {
            TLRPC.User user = zv1Var.f;
            boolean z2 = this.a;
            if (user != null || z2) {
                en7 messagesStorage = zv1Var.getMessagesStorage();
                messagesStorage.a.b(new fm7(messagesStorage, zv1Var.m6, new or1((byte) 1, this, z2), (byte) 0));
                return;
            }
        }
        zv1Var.Ga(zv1Var.t4, z);
    }
}
