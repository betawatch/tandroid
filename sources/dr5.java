// default package

import j$.util.Objects;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class dr5 extends kq5 {
    @Override // lq5
    public final /* bridge */ /* synthetic */ lq5 a(Object obj) {
        f(obj);
        return this;
    }

    public final void f(Object obj) {
        obj.getClass();
        c(obj);
    }

    public final er5 g() {
        int i = this.b;
        if (i == 0) {
            int i2 = er5.c;
            return fd9.s;
        }
        Object[] objArr = this.a;
        if (i != 1) {
            er5 p = er5.p(i, objArr);
            this.b = p.size();
            this.c = true;
            return p;
        }
        Object obj = objArr[0];
        Objects.requireNonNull(obj);
        int i3 = er5.c;
        return new hqa(obj);
    }
}
