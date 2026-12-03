// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class s5c implements h09 {
    public final /* synthetic */ TLRPC.TL_forumTopic a;
    public final /* synthetic */ t5c b;

    public s5c(t5c t5cVar, TLRPC.TL_forumTopic tL_forumTopic) {
        this.b = t5cVar;
        this.a = tL_forumTopic;
    }

    @Override // h09
    public final void f() {
        w5c w5cVar = this.b.a;
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        w5cVar.Z(tL_forumTopic.id);
        ol.e3(new heb(this, tL_forumTopic, (byte) 23), 300L);
    }

    @Override // h09
    public final void e(su7 su7Var) {
    }
}
