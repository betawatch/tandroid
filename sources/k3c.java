// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class k3c {
    public TLRPC.TL_forumTopic a;
    public fw9 b;
    public final /* synthetic */ o3c c;

    public k3c(o3c o3cVar) {
        this.c = o3cVar;
    }

    public final long a() {
        fw9 fw9Var = this.b;
        if (fw9Var != null) {
            return fw9Var.a;
        }
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        if (tL_forumTopic == null) {
            return 0L;
        }
        int i = o3c.r0;
        return this.c.c ? fh3.n(tL_forumTopic.from_id) : tL_forumTopic.id;
    }
}
