// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class nye {
    public TLRPC.TL_forumTopic a;
    public m3a b;
    public final /* synthetic */ rye c;

    public nye(rye ryeVar) {
        this.c = ryeVar;
    }

    public final long a() {
        m3a m3aVar = this.b;
        if (m3aVar != null) {
            return m3aVar.a;
        }
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        if (tL_forumTopic == null) {
            return 0L;
        }
        int i = rye.u0;
        return this.c.c ? gj3.n(tL_forumTopic.from_id) : tL_forumTopic.id;
    }
}
