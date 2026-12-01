// default package

import j$.util.Objects;
import java.util.AbstractMap;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class de9 extends pr5 {
    public final /* synthetic */ ee9 c;

    public de9(ee9 ee9Var) {
        this.c = ee9Var;
    }

    @Override // java.util.List
    public final Object get(int i) {
        ee9 ee9Var = this.c;
        x1f.j(i, ee9Var.h);
        Object[] objArr = ee9Var.e;
        int i2 = i << 1;
        boolean z = ee9Var.f;
        Object obj = objArr[i2 + (z ? 1 : 0)];
        Objects.requireNonNull(obj);
        Object obj2 = objArr[i2 + (!z ? 1 : 0)];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // jr5
    public final boolean m() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.c.h;
    }
}
