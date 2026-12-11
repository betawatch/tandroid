// default package

import j$.util.Objects;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class mu5 extends tt5 {
    @Override // ut5
    public final /* bridge */ /* synthetic */ ut5 a(Object obj) {
        f(obj);
        return this;
    }

    public final void f(Object obj) {
        obj.getClass();
        c(obj);
    }

    public final nu5 g() {
        int i = this.b;
        if (i == 0) {
            int i2 = nu5.c;
            return kh9.s;
        }
        Object[] objArr = this.a;
        if (i != 1) {
            nu5 p = nu5.p(i, objArr);
            this.b = p.size();
            this.c = true;
            return p;
        }
        Object obj = objArr[0];
        Objects.requireNonNull(obj);
        int i3 = nu5.c;
        return new uua(obj);
    }
}
