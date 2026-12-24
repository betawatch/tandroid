// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class flc {
    public TLRPC.TL_forumTopic a;
    public pba b;
    public final /* synthetic */ jlc c;

    public flc(jlc jlcVar) {
        this.c = jlcVar;
    }

    public final long a() {
        pba pbaVar = this.b;
        if (pbaVar != null) {
            return pbaVar.a;
        }
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        if (tL_forumTopic == null) {
            return 0L;
        }
        int i = jlc.u0;
        return this.c.c ? km3.n(tL_forumTopic.from_id) : tL_forumTopic.id;
    }
}
