// default package

import java.util.Set;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class nu5 extends kq {
    public final hi9 C() {
        if (this.b == 0) {
            return hi9.r;
        }
        return new hi9(this.b, (Object[]) this.c);
    }

    public final void D(zbc zbcVar, String str) {
        super.w(zbcVar, str);
    }

    public final void E(Set set) {
        super.x(set);
    }

    @Override // kq
    public final cv5 f() {
        throw new UnsupportedOperationException("Not supported for bimaps");
    }

    @Override // kq
    public final kq w(Object obj, Object obj2) {
        super.w(obj, obj2);
        return this;
    }

    @Override // kq
    public final kq x(Set set) {
        super.x(set);
        return this;
    }
}
