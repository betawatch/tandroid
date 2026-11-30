// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class a3c {
    public TLRPC.TL_forumTopic a;
    public vv9 b;
    public final /* synthetic */ e3c c;

    public a3c(e3c e3cVar) {
        this.c = e3cVar;
    }

    public final long a() {
        vv9 vv9Var = this.b;
        if (vv9Var != null) {
            return vv9Var.a;
        }
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        if (tL_forumTopic == null) {
            return 0L;
        }
        int i = e3c.r0;
        return this.c.c ? fg3.n(tL_forumTopic.from_id) : tL_forumTopic.id;
    }
}
