// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class qge extends uge {
    public int d;

    @Override // uge
    public final int a(che cheVar, wge wgeVar, pge pgeVar, int i, boolean z) {
        return Math.max(0, this.a - pgeVar.a(wgeVar, i));
    }

    @Override // uge
    public final void b(int i, int i2) {
        super.b(i, i2);
        this.d = Math.max(this.d, i + i2);
    }

    @Override // uge
    public final void c() {
        super.c();
        this.d = TLObject.FLAG_31;
    }

    @Override // uge
    public final int d(boolean z) {
        return Math.max(super.d(z), this.d);
    }
}
