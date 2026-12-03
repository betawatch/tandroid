// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class t5c implements j09 {
    public final /* synthetic */ TLRPC.TL_forumTopic a;
    public final /* synthetic */ u5c b;

    public t5c(u5c u5cVar, TLRPC.TL_forumTopic tL_forumTopic) {
        this.b = u5cVar;
        this.a = tL_forumTopic;
    }

    @Override // j09
    public final void f() {
        x5c x5cVar = this.b.a;
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        x5cVar.Z(tL_forumTopic.id);
        pl.f3(new ieb(this, tL_forumTopic, (byte) 23), 300L);
    }

    @Override // j09
    public final void e(tu7 tu7Var) {
    }
}
