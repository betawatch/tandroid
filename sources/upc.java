// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class upc implements gnb {
    public final /* synthetic */ aqc a;

    public upc(aqc aqcVar) {
        this.a = aqcVar;
    }

    @Override // gnb
    public final boolean b() {
        return this.a.b.a();
    }

    @Override // gnb
    public final boolean d() {
        return this.a.b.c();
    }

    @Override // gnb
    public final void e(TLRPC.Document document, String str, Object obj, mh7 mh7Var, boolean z, boolean z2, int i, int i2) {
        this.a.b.f(i, obj, document, z2);
    }
}
