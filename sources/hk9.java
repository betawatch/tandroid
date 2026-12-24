// default package

import j$.util.Objects;
import java.util.AbstractMap;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class hk9 extends lv5 {
    public final /* synthetic */ ik9 c;

    public hk9(ik9 ik9Var) {
        this.c = ik9Var;
    }

    @Override // java.util.List
    public final Object get(int i) {
        ik9 ik9Var = this.c;
        vaf.j(i, ik9Var.h);
        Object[] objArr = ik9Var.e;
        int i2 = i << 1;
        boolean z = ik9Var.f;
        Object obj = objArr[i2 + (z ? 1 : 0)];
        Objects.requireNonNull(obj);
        Object obj2 = objArr[i2 + (!z ? 1 : 0)];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // fv5
    public final boolean m() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.c.h;
    }
}
