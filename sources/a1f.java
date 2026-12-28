// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class a1f implements qcb {
    public final /* synthetic */ g1f a;

    public a1f(g1f g1fVar) {
        this.a = g1fVar;
    }

    @Override // qcb
    public final boolean b() {
        return this.a.b.a();
    }

    @Override // qcb
    public final void d(TLRPC.Document document, String str, Object obj, sa7 sa7Var, boolean z, boolean z2, int i, int i2) {
        this.a.b.f(i, obj, document, z2);
    }

    @Override // qcb
    public final boolean e() {
        return this.a.b.c();
    }
}
