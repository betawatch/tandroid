// default package

import j$.util.Objects;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class mv5 extends tu5 {
    @Override // uu5
    public final /* bridge */ /* synthetic */ uu5 a(Object obj) {
        f(obj);
        return this;
    }

    public final void f(Object obj) {
        obj.getClass();
        c(obj);
    }

    public final nv5 g() {
        int i = this.b;
        if (i == 0) {
            int i2 = nv5.c;
            return si9.s;
        }
        Object[] objArr = this.a;
        if (i != 1) {
            nv5 p = nv5.p(i, objArr);
            this.b = p.size();
            this.c = true;
            return p;
        }
        Object obj = objArr[0];
        Objects.requireNonNull(obj);
        int i3 = nv5.c;
        return new iwa(obj);
    }
}
