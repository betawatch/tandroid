// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class b8c implements y29 {
    public final /* synthetic */ TLRPC.TL_forumTopic a;
    public final /* synthetic */ c8c b;

    public b8c(c8c c8cVar, TLRPC.TL_forumTopic tL_forumTopic) {
        this.b = c8cVar;
        this.a = tL_forumTopic;
    }

    @Override // y29
    public final void e() {
        f8c f8cVar = this.b.a;
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        f8cVar.a0(tL_forumTopic.id);
        am.g3(new nqb((Object) this, (Object) tL_forumTopic, (byte) 14), 300L);
    }

    @Override // y29
    public final void b(cx7 cx7Var) {
    }
}
