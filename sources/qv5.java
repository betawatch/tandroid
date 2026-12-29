// default package

import j$.util.Objects;
import java.util.Collection;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class qv5 extends yu5 {
    @Override // zu5
    public final /* bridge */ /* synthetic */ zu5 a(Object obj) {
        f(obj);
        return this;
    }

    public final void f(Object obj) {
        obj.getClass();
        c(obj);
    }

    public final void g(Collection collection) {
        collection.getClass();
        d(collection);
    }

    public final rv5 h() {
        int i = this.b;
        if (i == 0) {
            int i2 = rv5.c;
            return nj9.s;
        }
        Object[] objArr = this.a;
        if (i != 1) {
            rv5 p = rv5.p(i, objArr);
            this.b = p.size();
            this.c = true;
            return p;
        }
        Object obj = objArr[0];
        Objects.requireNonNull(obj);
        int i3 = rv5.c;
        return new mwa(obj);
    }
}
