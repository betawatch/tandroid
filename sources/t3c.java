// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class t3c implements ny8 {
    public final /* synthetic */ TLRPC.TL_forumTopic a;
    public final /* synthetic */ u3c b;

    public t3c(u3c u3cVar, TLRPC.TL_forumTopic tL_forumTopic) {
        this.b = u3cVar;
        this.a = tL_forumTopic;
    }

    @Override // ny8
    public final void j() {
        x3c x3cVar = this.b.a;
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        x3cVar.Y(tL_forumTopic.id);
        hl.e3(new pcb(this, tL_forumTopic, (byte) 22), 300L);
    }

    @Override // ny8
    public final void e(ys7 ys7Var) {
    }
}
