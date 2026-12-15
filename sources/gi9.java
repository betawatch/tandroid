// default package

import j$.util.Objects;
import java.util.AbstractMap;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class gi9 extends wu5 {
    public final /* synthetic */ hi9 c;

    public gi9(hi9 hi9Var) {
        this.c = hi9Var;
    }

    @Override // java.util.List
    public final Object get(int i) {
        hi9 hi9Var = this.c;
        a7f.j(i, hi9Var.h);
        Object[] objArr = hi9Var.e;
        int i2 = i << 1;
        boolean z = hi9Var.f;
        Object obj = objArr[i2 + (z ? 1 : 0)];
        Objects.requireNonNull(obj);
        Object obj2 = objArr[i2 + (!z ? 1 : 0)];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // qu5
    public final boolean m() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.c.h;
    }
}
