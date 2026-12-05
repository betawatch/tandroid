// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class kdc implements wbb {
    public final /* synthetic */ qdc a;

    public kdc(qdc qdcVar) {
        this.a = qdcVar;
    }

    @Override // wbb
    public final boolean b() {
        return this.a.b.a();
    }

    @Override // wbb
    public final boolean c() {
        return this.a.b.c();
    }

    @Override // wbb
    public final void e(TLRPC.Document document, String str, Object obj, a97 a97Var, boolean z, boolean z2, int i, int i2) {
        this.a.b.f(i, obj, document, z2);
    }
}
