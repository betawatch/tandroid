// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class arb extends erb {
    public int d;

    @Override // erb
    public final int a(nrb nrbVar, grb grbVar, zqb zqbVar, int i, boolean z) {
        return Math.max(0, this.a - zqbVar.a(grbVar, i));
    }

    @Override // erb
    public final void b(int i, int i2) {
        super.b(i, i2);
        this.d = Math.max(this.d, i + i2);
    }

    @Override // erb
    public final void c() {
        super.c();
        this.d = TLObject.FLAG_31;
    }

    @Override // erb
    public final int d(boolean z) {
        return Math.max(super.d(z), this.d);
    }
}
