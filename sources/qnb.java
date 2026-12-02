// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class qnb extends unb {
    public int d;

    @Override // unb
    public final int a(dob dobVar, wnb wnbVar, pnb pnbVar, int i, boolean z) {
        return Math.max(0, this.a - pnbVar.a(wnbVar, i));
    }

    @Override // unb
    public final void b(int i, int i2) {
        super.b(i, i2);
        this.d = Math.max(this.d, i + i2);
    }

    @Override // unb
    public final void c() {
        super.c();
        this.d = TLObject.FLAG_31;
    }

    @Override // unb
    public final int d(boolean z) {
        return Math.max(super.d(z), this.d);
    }
}
