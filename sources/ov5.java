// default package

import j$.util.Objects;
import java.util.Collection;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class ov5 extends wu5 {
    @Override // xu5
    public final /* bridge */ /* synthetic */ xu5 a(Object obj) {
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

    public final pv5 h() {
        int i = this.b;
        if (i == 0) {
            int i2 = pv5.c;
            return vh9.s;
        }
        Object[] objArr = this.a;
        if (i != 1) {
            pv5 p = pv5.p(i, objArr);
            this.b = p.size();
            this.c = true;
            return p;
        }
        Object obj = objArr[0];
        Objects.requireNonNull(obj);
        int i3 = pv5.c;
        return new sua(obj);
    }
}
