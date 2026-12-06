// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class n7c implements z19 {
    public final /* synthetic */ TLRPC.TL_forumTopic a;
    public final /* synthetic */ o7c b;

    public n7c(o7c o7cVar, TLRPC.TL_forumTopic tL_forumTopic) {
        this.b = o7cVar;
        this.a = tL_forumTopic;
    }

    @Override // z19
    public final void h() {
        r7c r7cVar = this.b.a;
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        r7cVar.Z(tL_forumTopic.id);
        ul.f3(new x0c((Object) this, (Object) tL_forumTopic, (byte) 4), 300L);
    }

    @Override // z19
    public final void g(kw7 kw7Var) {
    }
}
