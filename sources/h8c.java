// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class h8c implements j39 {
    public final /* synthetic */ TLRPC.TL_forumTopic a;
    public final /* synthetic */ i8c b;

    public h8c(i8c i8cVar, TLRPC.TL_forumTopic tL_forumTopic) {
        this.b = i8cVar;
        this.a = tL_forumTopic;
    }

    @Override // j39
    public final void k() {
        l8c l8cVar = this.b.a;
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        l8cVar.Z(tL_forumTopic.id);
        bm.g3(new rqb((Object) this, (Object) tL_forumTopic, (byte) 14), 300L);
    }

    @Override // j39
    public final void f(px7 px7Var) {
    }
}
