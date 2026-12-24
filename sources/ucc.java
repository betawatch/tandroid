// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class ucc implements a69 {
    public final /* synthetic */ TLRPC.TL_forumTopic a;
    public final /* synthetic */ vcc b;

    public ucc(vcc vccVar, TLRPC.TL_forumTopic tL_forumTopic) {
        this.b = vccVar;
        this.a = tL_forumTopic;
    }

    @Override // a69
    public final void h() {
        ycc yccVar = this.b.a;
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        yccVar.Z(tL_forumTopic.id);
        bm.h3(new ijb(this, tL_forumTopic, (byte) 26), 300L);
    }

    @Override // a69
    public final void b(iz7 iz7Var) {
    }
}
