// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class jec implements cdb {
    public final /* synthetic */ pec a;

    public jec(pec pecVar) {
        this.a = pecVar;
    }

    @Override // cdb
    public final boolean b() {
        return this.a.b.a();
    }

    @Override // cdb
    public final boolean c() {
        return this.a.b.c();
    }

    @Override // cdb
    public final void e(TLRPC.Document document, String str, Object obj, la7 la7Var, boolean z, boolean z2, int i, int i2) {
        this.a.b.f(i, obj, document, z2);
    }
}
