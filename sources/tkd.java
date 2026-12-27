// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class tkd extends xkd {
    public int d;

    @Override // xkd
    public final int a(gld gldVar, zkd zkdVar, skd skdVar, int i, boolean z) {
        return Math.max(0, this.a - skdVar.a(zkdVar, i));
    }

    @Override // xkd
    public final void b(int i, int i2) {
        super.b(i, i2);
        this.d = Math.max(this.d, i + i2);
    }

    @Override // xkd
    public final void c() {
        super.c();
        this.d = TLObject.FLAG_31;
    }

    @Override // xkd
    public final int d(boolean z) {
        return Math.max(super.d(z), this.d);
    }
}
