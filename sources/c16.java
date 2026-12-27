// default package

import j$.util.Objects;
import java.util.Collection;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class c16 extends k06 {
    @Override // l06
    public final /* bridge */ /* synthetic */ l06 a(Object obj) {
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

    public final d16 h() {
        int i = this.b;
        if (i == 0) {
            int i2 = d16.c;
            return bq9.s;
        }
        Object[] objArr = this.a;
        if (i != 1) {
            d16 p = d16.p(i, objArr);
            this.b = p.size();
            this.c = true;
            return p;
        }
        Object obj = objArr[0];
        Objects.requireNonNull(obj);
        int i3 = d16.c;
        return new u4b(obj);
    }
}
