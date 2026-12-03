// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
