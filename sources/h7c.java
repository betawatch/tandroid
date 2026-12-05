// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class h7c implements q19 {
    public final /* synthetic */ TLRPC.TL_forumTopic a;
    public final /* synthetic */ i7c b;

    public h7c(i7c i7cVar, TLRPC.TL_forumTopic tL_forumTopic) {
        this.b = i7cVar;
        this.a = tL_forumTopic;
    }

    @Override // q19
    public final void d() {
        l7c l7cVar = this.b.a;
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        l7cVar.Z(tL_forumTopic.id);
        pl.f3(new q0c((Object) this, (Object) tL_forumTopic, (byte) 4), 300L);
    }

    @Override // q19
    public final void b(dw7 dw7Var) {
    }
}
