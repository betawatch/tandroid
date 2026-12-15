// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class bac implements d49 {
    public final /* synthetic */ TLRPC.TL_forumTopic a;
    public final /* synthetic */ cac b;

    public bac(cac cacVar, TLRPC.TL_forumTopic tL_forumTopic) {
        this.b = cacVar;
        this.a = tL_forumTopic;
    }

    @Override // d49
    public final void f() {
        fac facVar = this.b.a;
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        facVar.a0(tL_forumTopic.id);
        bm.g3(new gsb((Object) this, (Object) tL_forumTopic, (byte) 14), 300L);
    }

    @Override // d49
    public final void b(cy7 cy7Var) {
    }
}
