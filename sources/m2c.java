// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class m2c implements ex8 {
    public final /* synthetic */ TLRPC.TL_forumTopic a;
    public final /* synthetic */ n2c b;

    public m2c(n2c n2cVar, TLRPC.TL_forumTopic tL_forumTopic) {
        this.b = n2cVar;
        this.a = tL_forumTopic;
    }

    @Override // ex8
    public final void l() {
        q2c q2cVar = this.b.a;
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        q2cVar.X(tL_forumTopic.id);
        gl.e3(new pbb(this, tL_forumTopic, (byte) 21), 300L);
    }

    @Override // ex8
    public final void i(qr7 qr7Var) {
    }
}
