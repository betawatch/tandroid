// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class pnb extends tnb {
    public int d;

    @Override // tnb
    public final int a(cob cobVar, vnb vnbVar, onb onbVar, int i, boolean z) {
        return Math.max(0, this.a - onbVar.a(vnbVar, i));
    }

    @Override // tnb
    public final void b(int i, int i2) {
        super.b(i, i2);
        this.d = Math.max(this.d, i + i2);
    }

    @Override // tnb
    public final void c() {
        super.c();
        this.d = TLObject.FLAG_31;
    }

    @Override // tnb
    public final int d(boolean z) {
        return Math.max(super.d(z), this.d);
    }
}
