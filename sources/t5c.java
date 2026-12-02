// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
