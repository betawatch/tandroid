// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
