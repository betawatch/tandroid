// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class cbc implements r9b {
    public final /* synthetic */ ibc a;

    public cbc(ibc ibcVar) {
        this.a = ibcVar;
    }

    @Override // r9b
    public final boolean b() {
        return this.a.b.a();
    }

    @Override // r9b
    public final boolean c() {
        return this.a.b.c();
    }

    @Override // r9b
    public final void e(TLRPC.Document document, String str, Object obj, v77 v77Var, boolean z, boolean z2, int i, int i2) {
        this.a.b.f(i, obj, document, z2);
    }
}
