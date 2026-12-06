// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class pdc implements fcb {
    public final /* synthetic */ vdc a;

    public pdc(vdc vdcVar) {
        this.a = vdcVar;
    }

    @Override // fcb
    public final boolean b() {
        return this.a.b.a();
    }

    @Override // fcb
    public final boolean c() {
        return this.a.b.c();
    }

    @Override // fcb
    public final void e(TLRPC.Document document, String str, Object obj, g97 g97Var, boolean z, boolean z2, int i, int i2) {
        this.a.b.f(i, obj, document, z2);
    }
}
