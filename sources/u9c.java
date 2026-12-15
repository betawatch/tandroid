// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class u9c implements a49 {
    public final /* synthetic */ TLRPC.TL_forumTopic a;
    public final /* synthetic */ v9c b;

    public u9c(v9c v9cVar, TLRPC.TL_forumTopic tL_forumTopic) {
        this.b = v9cVar;
        this.a = tL_forumTopic;
    }

    @Override // a49
    public final void f() {
        y9c y9cVar = this.b.a;
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        y9cVar.a0(tL_forumTopic.id);
        bm.g3(new zrb((Object) this, (Object) tL_forumTopic, (byte) 14), 300L);
    }

    @Override // a49
    public final void b(zx7 zx7Var) {
    }
}
