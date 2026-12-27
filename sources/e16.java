// default package

import j$.util.Objects;
import java.util.Collection;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class e16 extends m06 {
    @Override // n06
    public final /* bridge */ /* synthetic */ n06 a(Object obj) {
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

    public final f16 h() {
        int i = this.b;
        if (i == 0) {
            int i2 = f16.c;
            return ar9.s;
        }
        Object[] objArr = this.a;
        if (i != 1) {
            f16 p = f16.p(i, objArr);
            this.b = p.size();
            this.c = true;
            return p;
        }
        Object obj = objArr[0];
        Objects.requireNonNull(obj);
        int i3 = f16.c;
        return new t5b(obj);
    }
}
