// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class hac {
    public TLRPC.TL_forumTopic a;
    public g2a b;
    public final /* synthetic */ lac c;

    public hac(lac lacVar) {
        this.c = lacVar;
    }

    public final long a() {
        g2a g2aVar = this.b;
        if (g2aVar != null) {
            return g2aVar.a;
        }
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        if (tL_forumTopic == null) {
            return 0L;
        }
        int i = lac.r0;
        return this.c.c ? ri3.n(tL_forumTopic.from_id) : tL_forumTopic.id;
    }
}
