// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class mlb extends qlb {
    public int d;

    @Override // qlb
    public final int a(zlb zlbVar, slb slbVar, llb llbVar, int i, boolean z) {
        return Math.max(0, this.a - llbVar.a(slbVar, i));
    }

    @Override // qlb
    public final void b(int i, int i2) {
        super.b(i, i2);
        this.d = Math.max(this.d, i + i2);
    }

    @Override // qlb
    public final void c() {
        super.c();
        this.d = TLObject.FLAG_31;
    }

    @Override // qlb
    public final int d(boolean z) {
        return Math.max(super.d(z), this.d);
    }
}
