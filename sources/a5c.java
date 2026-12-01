// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class a5c implements rz8 {
    public final /* synthetic */ TLRPC.TL_forumTopic a;
    public final /* synthetic */ b5c b;

    public a5c(b5c b5cVar, TLRPC.TL_forumTopic tL_forumTopic) {
        this.b = b5cVar;
        this.a = tL_forumTopic;
    }

    @Override // rz8
    public final void m() {
        e5c e5cVar = this.b.a;
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        e5cVar.Z(tL_forumTopic.id);
        gl.e3(new pdb(this, tL_forumTopic, (byte) 23), 300L);
    }

    @Override // rz8
    public final void e(du7 du7Var) {
    }
}
