// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class iob extends mob {
    public int d;

    @Override // mob
    public final int a(vob vobVar, oob oobVar, hob hobVar, int i, boolean z) {
        return Math.max(0, this.a - hobVar.a(oobVar, i));
    }

    @Override // mob
    public final void b(int i, int i2) {
        super.b(i, i2);
        this.d = Math.max(this.d, i + i2);
    }

    @Override // mob
    public final void c() {
        super.c();
        this.d = TLObject.FLAG_31;
    }

    @Override // mob
    public final int d(boolean z) {
        return Math.max(super.d(z), this.d);
    }
}
