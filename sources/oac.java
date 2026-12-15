// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class oac {
    public TLRPC.TL_forumTopic a;
    public j2a b;
    public final /* synthetic */ sac c;

    public oac(sac sacVar) {
        this.c = sacVar;
    }

    public final long a() {
        j2a j2aVar = this.b;
        if (j2aVar != null) {
            return j2aVar.a;
        }
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        if (tL_forumTopic == null) {
            return 0L;
        }
        int i = sac.r0;
        return this.c.c ? si3.n(tL_forumTopic.from_id) : tL_forumTopic.id;
    }
}
