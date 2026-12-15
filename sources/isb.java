// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class isb extends msb {
    public int d;

    @Override // msb
    public final int a(vsb vsbVar, osb osbVar, hsb hsbVar, int i, boolean z) {
        return Math.max(0, this.a - hsbVar.a(osbVar, i));
    }

    @Override // msb
    public final void b(int i, int i2) {
        super.b(i, i2);
        this.d = Math.max(this.d, i + i2);
    }

    @Override // msb
    public final void c() {
        super.c();
        this.d = TLObject.FLAG_31;
    }

    @Override // msb
    public final int d(boolean z) {
        return Math.max(super.d(z), this.d);
    }
}
