// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class pq1 implements mh7 {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ qq1 b;

    public pq1(qq1 qq1Var, boolean z) {
        this.b = qq1Var;
        this.a = z;
    }

    @Override // mh7
    public final void A(boolean z) {
        cv1 cv1Var = this.b.b;
        if (z) {
            TLRPC.User user = cv1Var.f;
            boolean z2 = this.a;
            if (user != null || z2) {
                uh7 messagesStorage = cv1Var.getMessagesStorage();
                messagesStorage.a.c(new vg7(messagesStorage, cv1Var.l6, new oq1((byte) 1, this, z2), (byte) 0));
                return;
            }
        }
        cv1Var.Ga(cv1Var.s4, z);
    }
}
