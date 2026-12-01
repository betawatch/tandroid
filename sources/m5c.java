// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class m5c {
    public TLRPC.TL_forumTopic a;
    public fy9 b;
    public final /* synthetic */ q5c c;

    public m5c(q5c q5cVar) {
        this.c = q5cVar;
    }

    public final long a() {
        fy9 fy9Var = this.b;
        if (fy9Var != null) {
            return fy9Var.a;
        }
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        if (tL_forumTopic == null) {
            return 0L;
        }
        int i = q5c.r0;
        return this.c.c ? bh3.n(tL_forumTopic.from_id) : tL_forumTopic.id;
    }
}
