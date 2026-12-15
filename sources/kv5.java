// default package

import j$.util.Objects;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class kv5 extends ru5 {
    @Override // su5
    public final /* bridge */ /* synthetic */ su5 a(Object obj) {
        f(obj);
        return this;
    }

    public final void f(Object obj) {
        obj.getClass();
        c(obj);
    }

    public final lv5 g() {
        int i = this.b;
        if (i == 0) {
            int i2 = lv5.c;
            return qi9.s;
        }
        Object[] objArr = this.a;
        if (i != 1) {
            lv5 p = lv5.p(i, objArr);
            this.b = p.size();
            this.c = true;
            return p;
        }
        Object obj = objArr[0];
        Objects.requireNonNull(obj);
        int i3 = lv5.c;
        return new gwa(obj);
    }
}
