// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ijc implements rb9 {
    public final /* synthetic */ TLRPC.TL_forumTopic a;
    public final /* synthetic */ jjc b;

    public ijc(jjc jjcVar, TLRPC.TL_forumTopic tL_forumTopic) {
        this.b = jjcVar;
        this.a = tL_forumTopic;
    }

    @Override // rb9
    public final void i() {
        mjc mjcVar = this.b.a;
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        mjcVar.g0(tL_forumTopic.id);
        cn.h3(new wbc(this, tL_forumTopic, (byte) 6), 300L);
    }

    @Override // rb9
    public final void h(h58 h58Var) {
    }
}
