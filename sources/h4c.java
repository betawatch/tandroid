// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class h4c {
    public TLRPC.TL_forumTopic a;
    public dx9 b;
    public final /* synthetic */ l4c c;

    public h4c(l4c l4cVar) {
        this.c = l4cVar;
    }

    public final long a() {
        dx9 dx9Var = this.b;
        if (dx9Var != null) {
            return dx9Var.a;
        }
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        if (tL_forumTopic == null) {
            return 0L;
        }
        int i = l4c.r0;
        return this.c.c ? ig3.n(tL_forumTopic.from_id) : tL_forumTopic.id;
    }
}
