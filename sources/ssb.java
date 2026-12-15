// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class ssb extends wsb {
    public int d;

    @Override // wsb
    public final int a(ftb ftbVar, ysb ysbVar, rsb rsbVar, int i, boolean z) {
        return Math.max(0, this.a - rsbVar.a(ysbVar, i));
    }

    @Override // wsb
    public final void b(int i, int i2) {
        super.b(i, i2);
        this.d = Math.max(this.d, i + i2);
    }

    @Override // wsb
    public final void c() {
        super.c();
        this.d = TLObject.FLAG_31;
    }

    @Override // wsb
    public final int d(boolean z) {
        return Math.max(super.d(z), this.d);
    }
}
