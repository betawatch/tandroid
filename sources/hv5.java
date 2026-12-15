// default package

import j$.util.Objects;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class hv5 extends ou5 {
    @Override // pu5
    public final /* bridge */ /* synthetic */ pu5 a(Object obj) {
        f(obj);
        return this;
    }

    public final void f(Object obj) {
        obj.getClass();
        c(obj);
    }

    public final iv5 g() {
        int i = this.b;
        if (i == 0) {
            int i2 = iv5.c;
            return mi9.s;
        }
        Object[] objArr = this.a;
        if (i != 1) {
            iv5 p = iv5.p(i, objArr);
            this.b = p.size();
            this.c = true;
            return p;
        }
        Object obj = objArr[0];
        Objects.requireNonNull(obj);
        int i3 = iv5.c;
        return new cwa(obj);
    }
}
