// default package

import j$.util.Objects;
import java.util.Collection;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class i16 extends q06 {
    @Override // r06
    public final /* bridge */ /* synthetic */ r06 a(Object obj) {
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

    public final j16 h() {
        int i = this.b;
        if (i == 0) {
            int i2 = j16.c;
            return gq9.s;
        }
        Object[] objArr = this.a;
        if (i != 1) {
            j16 p = j16.p(i, objArr);
            this.b = p.size();
            this.c = true;
            return p;
        }
        Object obj = objArr[0];
        Objects.requireNonNull(obj);
        int i3 = j16.c;
        return new b5b(obj);
    }
}
