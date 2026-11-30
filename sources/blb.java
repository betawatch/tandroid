// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class blb extends flb {
    public int d;

    @Override // flb
    public final int a(olb olbVar, hlb hlbVar, alb albVar, int i, boolean z) {
        return Math.max(0, this.a - albVar.a(hlbVar, i));
    }

    @Override // flb
    public final void b(int i, int i2) {
        super.b(i, i2);
        this.d = Math.max(this.d, i + i2);
    }

    @Override // flb
    public final void c() {
        super.c();
        this.d = TLObject.FLAG_31;
    }

    @Override // flb
    public final int d(boolean z) {
        return Math.max(super.d(z), this.d);
    }
}
