// default package

import java.util.Set;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class ou5 extends kq {
    public final ii9 C() {
        if (this.b == 0) {
            return ii9.r;
        }
        return new ii9(this.b, (Object[]) this.c);
    }

    public final void D(bcc bccVar, String str) {
        super.w(bccVar, str);
    }

    public final void E(Set set) {
        super.x(set);
    }

    @Override // kq
    public final dv5 f() {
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
