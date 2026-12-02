// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class o5c {
    public TLRPC.TL_forumTopic a;
    public gy9 b;
    public final /* synthetic */ s5c c;

    public o5c(s5c s5cVar) {
        this.c = s5cVar;
    }

    public final long a() {
        gy9 gy9Var = this.b;
        if (gy9Var != null) {
            return gy9Var.a;
        }
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        if (tL_forumTopic == null) {
            return 0L;
        }
        int i = s5c.r0;
        return this.c.c ? bh3.n(tL_forumTopic.from_id) : tL_forumTopic.id;
    }
}
