// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class hdc {
    public TLRPC.TL_forumTopic a;
    public g4a b;
    public final /* synthetic */ ldc c;

    public hdc(ldc ldcVar) {
        this.c = ldcVar;
    }

    public final long a() {
        g4a g4aVar = this.b;
        if (g4aVar != null) {
            return g4aVar.a;
        }
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        if (tL_forumTopic == null) {
            return 0L;
        }
        int i = ldc.r0;
        return this.c.c ? qi3.n(tL_forumTopic.from_id) : tL_forumTopic.id;
    }
}
