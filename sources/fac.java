// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class fac implements g49 {
    public final /* synthetic */ TLRPC.TL_forumTopic a;
    public final /* synthetic */ gac b;

    public fac(gac gacVar, TLRPC.TL_forumTopic tL_forumTopic) {
        this.b = gacVar;
        this.a = tL_forumTopic;
    }

    @Override // g49
    public final void f() {
        jac jacVar = this.b.a;
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        jacVar.a0(tL_forumTopic.id);
        bm.g3(new cpb((Object) this, (Object) tL_forumTopic, (byte) 15), 300L);
    }

    @Override // g49
    public final void b(fy7 fy7Var) {
    }
}
