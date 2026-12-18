// default package

import j$.util.Objects;
import java.util.Collection;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class f06 extends nz5 {
    @Override // oz5
    public final /* bridge */ /* synthetic */ oz5 a(Object obj) {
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

    public final g06 h() {
        int i = this.b;
        if (i == 0) {
            int i2 = g06.c;
            return op9.s;
        }
        Object[] objArr = this.a;
        if (i != 1) {
            g06 p = g06.p(i, objArr);
            this.b = p.size();
            this.c = true;
            return p;
        }
        Object obj = objArr[0];
        Objects.requireNonNull(obj);
        int i3 = g06.c;
        return new e4b(obj);
    }
}
