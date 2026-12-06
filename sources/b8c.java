// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class b8c {
    public TLRPC.TL_forumTopic a;
    public o0a b;
    public final /* synthetic */ f8c c;

    public b8c(f8c f8cVar) {
        this.c = f8cVar;
    }

    public final long a() {
        o0a o0aVar = this.b;
        if (o0aVar != null) {
            return o0aVar.a;
        }
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        if (tL_forumTopic == null) {
            return 0L;
        }
        int i = f8c.r0;
        return this.c.c ? ai3.n(tL_forumTopic.from_id) : tL_forumTopic.id;
    }
}
