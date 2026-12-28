// default package

import j$.util.Objects;
import java.util.AbstractMap;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class ph9 extends dv5 {
    public final /* synthetic */ qh9 c;

    public ph9(qh9 qh9Var) {
        this.c = qh9Var;
    }

    @Override // java.util.List
    public final Object get(int i) {
        qh9 qh9Var = this.c;
        evh.j(i, qh9Var.h);
        Object[] objArr = qh9Var.e;
        int i2 = i << 1;
        boolean z = qh9Var.f;
        Object obj = objArr[i2 + (z ? 1 : 0)];
        Objects.requireNonNull(obj);
        Object obj2 = objArr[i2 + (!z ? 1 : 0)];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // yu5
    public final boolean m() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.c.h;
    }
}
