// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ur1 implements xj7 {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ vr1 b;

    public ur1(vr1 vr1Var, boolean z) {
        this.b = vr1Var;
        this.a = z;
    }

    @Override // xj7
    public final void i(boolean z) {
        gw1 gw1Var = this.b.b;
        if (z) {
            TLRPC.User user = gw1Var.f;
            boolean z2 = this.a;
            if (user != null || z2) {
                gk7 messagesStorage = gw1Var.getMessagesStorage();
                messagesStorage.a.b(new gj7(messagesStorage, gw1Var.l6, new tr1((byte) 1, this, z2), (byte) 0));
                return;
            }
        }
        gw1Var.Ha(gw1Var.s4, z);
    }
}
