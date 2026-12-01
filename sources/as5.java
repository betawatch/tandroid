// default package

import j$.util.Objects;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class as5 extends hr5 {
    @Override // ir5
    public final /* bridge */ /* synthetic */ ir5 a(Object obj) {
        f(obj);
        return this;
    }

    public final void f(Object obj) {
        obj.getClass();
        c(obj);
    }

    public final bs5 g() {
        int i = this.b;
        if (i == 0) {
            int i2 = bs5.c;
            return je9.s;
        }
        Object[] objArr = this.a;
        if (i != 1) {
            bs5 p = bs5.p(i, objArr);
            this.b = p.size();
            this.c = true;
            return p;
        }
        Object obj = objArr[0];
        Objects.requireNonNull(obj);
        int i3 = bs5.c;
        return new nra(obj);
    }
}
