// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class bvb extends fvb {
    public int d;

    @Override // fvb
    public final int a(ovb ovbVar, hvb hvbVar, avb avbVar, int i, boolean z) {
        return Math.max(0, this.a - avbVar.a(hvbVar, i));
    }

    @Override // fvb
    public final void b(int i, int i2) {
        super.b(i, i2);
        this.d = Math.max(this.d, i + i2);
    }

    @Override // fvb
    public final void c() {
        super.c();
        this.d = TLObject.FLAG_31;
    }

    @Override // fvb
    public final int d(boolean z) {
        return Math.max(super.d(z), this.d);
    }
}
