// default package

import java.util.Set;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class qu5 extends kq {
    public final ki9 C() {
        if (this.b == 0) {
            return ki9.r;
        }
        return new ki9(this.b, (Object[]) this.c);
    }

    public final void D(dcc dccVar, String str) {
        super.w(dccVar, str);
    }

    public final void E(Set set) {
        super.x(set);
    }

    @Override // kq
    public final fv5 f() {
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
