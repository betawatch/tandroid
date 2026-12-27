// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class cmd extends gmd {
    public int d;

    @Override // gmd
    public final int a(pmd pmdVar, imd imdVar, bmd bmdVar, int i, boolean z) {
        return Math.max(0, this.a - bmdVar.a(imdVar, i));
    }

    @Override // gmd
    public final void b(int i, int i2) {
        super.b(i, i2);
        this.d = Math.max(this.d, i + i2);
    }

    @Override // gmd
    public final void c() {
        super.c();
        this.d = TLObject.FLAG_31;
    }

    @Override // gmd
    public final int d(boolean z) {
        return Math.max(super.d(z), this.d);
    }
}
