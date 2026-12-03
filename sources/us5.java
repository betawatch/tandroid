// default package

import j$.util.Objects;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class us5 extends bs5 {
    @Override // cs5
    public final /* bridge */ /* synthetic */ cs5 a(Object obj) {
        f(obj);
        return this;
    }

    public final void f(Object obj) {
        obj.getClass();
        c(obj);
    }

    public final vs5 g() {
        int i = this.b;
        if (i == 0) {
            int i2 = vs5.c;
            return af9.s;
        }
        Object[] objArr = this.a;
        if (i != 1) {
            vs5 p = vs5.p(i, objArr);
            this.b = p.size();
            this.c = true;
            return p;
        }
        Object obj = objArr[0];
        Objects.requireNonNull(obj);
        int i3 = vs5.c;
        return new esa(obj);
    }
}
