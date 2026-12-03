// default package

import j$.util.Objects;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class ts5 extends as5 {
    @Override // bs5
    public final /* bridge */ /* synthetic */ bs5 a(Object obj) {
        f(obj);
        return this;
    }

    public final void f(Object obj) {
        obj.getClass();
        c(obj);
    }

    public final us5 g() {
        int i = this.b;
        if (i == 0) {
            int i2 = us5.c;
            return ze9.s;
        }
        Object[] objArr = this.a;
        if (i != 1) {
            us5 p = us5.p(i, objArr);
            this.b = p.size();
            this.c = true;
            return p;
        }
        Object obj = objArr[0];
        Objects.requireNonNull(obj);
        int i3 = us5.c;
        return new dsa(obj);
    }
}
