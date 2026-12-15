// default package

import j$.util.Objects;
import java.util.AbstractMap;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class ki9 extends zu5 {
    public final /* synthetic */ li9 c;

    public ki9(li9 li9Var) {
        this.c = li9Var;
    }

    @Override // java.util.List
    public final Object get(int i) {
        li9 li9Var = this.c;
        m7f.j(i, li9Var.h);
        Object[] objArr = li9Var.e;
        int i2 = i << 1;
        boolean z = li9Var.f;
        Object obj = objArr[i2 + (z ? 1 : 0)];
        Objects.requireNonNull(obj);
        Object obj2 = objArr[i2 + (!z ? 1 : 0)];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // tu5
    public final boolean m() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.c.h;
    }
}
