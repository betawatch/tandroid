// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class j2e implements nb9 {
    public final /* synthetic */ TLRPC.TL_forumTopic a;
    public final /* synthetic */ k2e b;

    public j2e(k2e k2eVar, TLRPC.TL_forumTopic tL_forumTopic) {
        this.b = k2eVar;
        this.a = tL_forumTopic;
    }

    @Override // nb9
    public final void m() {
        n2e n2eVar = this.b.a;
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        n2eVar.h0(tL_forumTopic.id);
        an.i3(new vvd(this, tL_forumTopic, (byte) 5), 300L);
    }

    @Override // nb9
    public final void i(c58 c58Var) {
    }
}
