// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class jmb extends nmb {
    public int d;

    @Override // nmb
    public final int a(wmb wmbVar, pmb pmbVar, imb imbVar, int i, boolean z) {
        return Math.max(0, this.a - imbVar.a(pmbVar, i));
    }

    @Override // nmb
    public final void b(int i, int i2) {
        super.b(i, i2);
        this.d = Math.max(this.d, i + i2);
    }

    @Override // nmb
    public final void c() {
        super.c();
        this.d = TLObject.FLAG_31;
    }

    @Override // nmb
    public final int d(boolean z) {
        return Math.max(super.d(z), this.d);
    }
}
