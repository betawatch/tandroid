// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class h6c {
    public TLRPC.TL_forumTopic a;
    public wy9 b;
    public final /* synthetic */ l6c c;

    public h6c(l6c l6cVar) {
        this.c = l6cVar;
    }

    public final long a() {
        wy9 wy9Var = this.b;
        if (wy9Var != null) {
            return wy9Var.a;
        }
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        if (tL_forumTopic == null) {
            return 0L;
        }
        int i = l6c.r0;
        return this.c.c ? vh3.n(tL_forumTopic.from_id) : tL_forumTopic.id;
    }
}
