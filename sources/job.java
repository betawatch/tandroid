// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class job extends nob {
    public int d;

    @Override // nob
    public final int a(wob wobVar, pob pobVar, iob iobVar, int i, boolean z) {
        return Math.max(0, this.a - iobVar.a(pobVar, i));
    }

    @Override // nob
    public final void b(int i, int i2) {
        super.b(i, i2);
        this.d = Math.max(this.d, i + i2);
    }

    @Override // nob
    public final void c() {
        super.c();
        this.d = TLObject.FLAG_31;
    }

    @Override // nob
    public final int d(boolean z) {
        return Math.max(super.d(z), this.d);
    }
}
