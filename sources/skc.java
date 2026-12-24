// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class skc implements qc9 {
    public final /* synthetic */ TLRPC.TL_forumTopic a;
    public final /* synthetic */ tkc b;

    public skc(tkc tkcVar, TLRPC.TL_forumTopic tL_forumTopic) {
        this.b = tkcVar;
        this.a = tL_forumTopic;
    }

    @Override // qc9
    public final void i() {
        wkc wkcVar = this.b.a;
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        wkcVar.g0(tL_forumTopic.id);
        cn.h3(new y9c((Object) this, (Object) tL_forumTopic, (byte) 10), 300L);
    }

    @Override // qc9
    public final void h(v58 v58Var) {
    }
}
