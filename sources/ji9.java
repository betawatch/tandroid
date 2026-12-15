// default package

import j$.util.Objects;
import java.util.AbstractMap;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class ji9 extends yu5 {
    public final /* synthetic */ ki9 c;

    public ji9(ki9 ki9Var) {
        this.c = ki9Var;
    }

    @Override // java.util.List
    public final Object get(int i) {
        ki9 ki9Var = this.c;
        k7f.j(i, ki9Var.h);
        Object[] objArr = ki9Var.e;
        int i2 = i << 1;
        boolean z = ki9Var.f;
        Object obj = objArr[i2 + (z ? 1 : 0)];
        Objects.requireNonNull(obj);
        Object obj2 = objArr[i2 + (!z ? 1 : 0)];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // su5
    public final boolean m() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.c.h;
    }
}
