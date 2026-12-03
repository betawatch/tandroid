// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class g6c {
    public TLRPC.TL_forumTopic a;
    public vy9 b;
    public final /* synthetic */ k6c c;

    public g6c(k6c k6cVar) {
        this.c = k6cVar;
    }

    public final long a() {
        vy9 vy9Var = this.b;
        if (vy9Var != null) {
            return vy9Var.a;
        }
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        if (tL_forumTopic == null) {
            return 0L;
        }
        int i = k6c.r0;
        return this.c.c ? uh3.n(tL_forumTopic.from_id) : tL_forumTopic.id;
    }
}
