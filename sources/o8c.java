// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class o8c {
    public TLRPC.TL_forumTopic a;
    public a1a b;
    public final /* synthetic */ s8c c;

    public o8c(s8c s8cVar) {
        this.c = s8cVar;
    }

    public final long a() {
        a1a a1aVar = this.b;
        if (a1aVar != null) {
            return a1aVar.a;
        }
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        if (tL_forumTopic == null) {
            return 0L;
        }
        int i = s8c.r0;
        return this.c.c ? fi3.n(tL_forumTopic.from_id) : tL_forumTopic.id;
    }
}
