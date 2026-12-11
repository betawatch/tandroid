// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class eec implements xcb {
    public final /* synthetic */ kec a;

    public eec(kec kecVar) {
        this.a = kecVar;
    }

    @Override // xcb
    public final boolean b() {
        return this.a.b.a();
    }

    @Override // xcb
    public final boolean c() {
        return this.a.b.c();
    }

    @Override // xcb
    public final void e(TLRPC.Document document, String str, Object obj, y97 y97Var, boolean z, boolean z2, int i, int i2) {
        this.a.b.f(i, obj, document, z2);
    }
}
