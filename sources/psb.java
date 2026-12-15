// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class psb extends tsb {
    public int d;

    @Override // tsb
    public final int a(ctb ctbVar, vsb vsbVar, osb osbVar, int i, boolean z) {
        return Math.max(0, this.a - osbVar.a(vsbVar, i));
    }

    @Override // tsb
    public final void b(int i, int i2) {
        super.b(i, i2);
        this.d = Math.max(this.d, i + i2);
    }

    @Override // tsb
    public final void c() {
        super.c();
        this.d = TLObject.FLAG_31;
    }

    @Override // tsb
    public final int d(boolean z) {
        return Math.max(super.d(z), this.d);
    }
}
