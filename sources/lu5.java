// default package

import java.util.Set;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class lu5 extends kq {
    public final ei9 C() {
        if (this.b == 0) {
            return ei9.r;
        }
        return new ei9(this.b, (Object[]) this.c);
    }

    public final void D(sbc sbcVar, String str) {
        super.w(sbcVar, str);
    }

    public final void E(Set set) {
        super.x(set);
    }

    @Override // kq
    public final av5 f() {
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
