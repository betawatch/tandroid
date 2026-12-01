// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
