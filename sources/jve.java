// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class jve {
    public TLRPC.TL_forumTopic a;
    public r1a b;
    public final /* synthetic */ nve c;

    public jve(nve nveVar) {
        this.c = nveVar;
    }

    public final long a() {
        r1a r1aVar = this.b;
        if (r1aVar != null) {
            return r1aVar.a;
        }
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        if (tL_forumTopic == null) {
            return 0L;
        }
        int i = nve.u0;
        return this.c.c ? fj3.n(tL_forumTopic.from_id) : tL_forumTopic.id;
    }
}
