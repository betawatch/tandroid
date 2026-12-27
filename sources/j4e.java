// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class j4e {
    public TLRPC.TL_forumTopic a;
    public hba b;
    public final /* synthetic */ n4e c;

    public j4e(n4e n4eVar) {
        this.c = n4eVar;
    }

    public final long a() {
        hba hbaVar = this.b;
        if (hbaVar != null) {
            return hbaVar.a;
        }
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        if (tL_forumTopic == null) {
            return 0L;
        }
        int i = n4e.u0;
        return this.c.c ? dm3.n(tL_forumTopic.from_id) : tL_forumTopic.id;
    }
}
