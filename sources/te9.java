// default package

import j$.util.Objects;
import java.util.AbstractMap;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class te9 extends is5 {
    public final /* synthetic */ ue9 c;

    public te9(ue9 ue9Var) {
        this.c = ue9Var;
    }

    @Override // java.util.List
    public final Object get(int i) {
        ue9 ue9Var = this.c;
        v2f.j(i, ue9Var.h);
        Object[] objArr = ue9Var.e;
        int i2 = i << 1;
        boolean z = ue9Var.f;
        Object obj = objArr[i2 + (z ? 1 : 0)];
        Objects.requireNonNull(obj);
        Object obj2 = objArr[i2 + (!z ? 1 : 0)];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // cs5
    public final boolean m() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.c.h;
    }
}
