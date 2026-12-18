// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class oic implements ya9 {
    public final /* synthetic */ TLRPC.TL_forumTopic a;
    public final /* synthetic */ pic b;

    public oic(pic picVar, TLRPC.TL_forumTopic tL_forumTopic) {
        this.b = picVar;
        this.a = tL_forumTopic;
    }

    @Override // ya9
    public final void h() {
        sic sicVar = this.b.a;
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        sicVar.g0(tL_forumTopic.id);
        cm.g3(new nic((Object) this, (Object) tL_forumTopic, (byte) 0), 300L);
    }

    @Override // ya9
    public final void g(g48 g48Var) {
    }
}
