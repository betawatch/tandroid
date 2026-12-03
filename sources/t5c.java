// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class t5c implements i09 {
    public final /* synthetic */ TLRPC.TL_forumTopic a;
    public final /* synthetic */ u5c b;

    public t5c(u5c u5cVar, TLRPC.TL_forumTopic tL_forumTopic) {
        this.b = u5cVar;
        this.a = tL_forumTopic;
    }

    @Override // i09
    public final void f() {
        x5c x5cVar = this.b.a;
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        x5cVar.Z(tL_forumTopic.id);
        ol.e3(new ieb(this, tL_forumTopic, (byte) 23), 300L);
    }

    @Override // i09
    public final void e(tu7 tu7Var) {
    }
}
