// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class dac implements e49 {
    public final /* synthetic */ TLRPC.TL_forumTopic a;
    public final /* synthetic */ eac b;

    public dac(eac eacVar, TLRPC.TL_forumTopic tL_forumTopic) {
        this.b = eacVar;
        this.a = tL_forumTopic;
    }

    @Override // e49
    public final void f() {
        hac hacVar = this.b.a;
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        hacVar.a0(tL_forumTopic.id);
        bm.g3(new apb((Object) this, (Object) tL_forumTopic, (byte) 15), 300L);
    }

    @Override // e49
    public final void b(dy7 dy7Var) {
    }
}
