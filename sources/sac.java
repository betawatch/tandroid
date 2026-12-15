// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class sac {
    public TLRPC.TL_forumTopic a;
    public m2a b;
    public final /* synthetic */ wac c;

    public sac(wac wacVar) {
        this.c = wacVar;
    }

    public final long a() {
        m2a m2aVar = this.b;
        if (m2aVar != null) {
            return m2aVar.a;
        }
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        if (tL_forumTopic == null) {
            return 0L;
        }
        int i = wac.r0;
        return this.c.c ? si3.n(tL_forumTopic.from_id) : tL_forumTopic.id;
    }
}
