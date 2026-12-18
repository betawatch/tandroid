// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class bjc {
    public TLRPC.TL_forumTopic a;
    public baa b;
    public final /* synthetic */ fjc c;

    public bjc(fjc fjcVar) {
        this.c = fjcVar;
    }

    public final long a() {
        baa baaVar = this.b;
        if (baaVar != null) {
            return baaVar.a;
        }
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        if (tL_forumTopic == null) {
            return 0L;
        }
        int i = fjc.u0;
        return this.c.c ? gl3.n(tL_forumTopic.from_id) : tL_forumTopic.id;
    }
}
