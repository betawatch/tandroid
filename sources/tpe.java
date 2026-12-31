// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class tpe extends xpe {
    public int d;

    @Override // xpe
    public final int a(fqe fqeVar, zpe zpeVar, spe speVar, int i, boolean z) {
        return Math.max(0, this.a - speVar.a(zpeVar, i));
    }

    @Override // xpe
    public final void b(int i, int i2) {
        super.b(i, i2);
        this.d = Math.max(this.d, i + i2);
    }

    @Override // xpe
    public final void c() {
        super.c();
        this.d = TLObject.FLAG_31;
    }

    @Override // xpe
    public final int d(boolean z) {
        return Math.max(super.d(z), this.d);
    }
}
