// default package

import j$.util.Objects;
import java.util.AbstractMap;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class hj9 extends fv5 {
    public final /* synthetic */ ij9 c;

    public hj9(ij9 ij9Var) {
        this.c = ij9Var;
    }

    @Override // java.util.List
    public final Object get(int i) {
        ij9 ij9Var = this.c;
        wyh.j(i, ij9Var.h);
        Object[] objArr = ij9Var.e;
        int i2 = i << 1;
        boolean z = ij9Var.f;
        Object obj = objArr[i2 + (z ? 1 : 0)];
        Objects.requireNonNull(obj);
        Object obj2 = objArr[i2 + (!z ? 1 : 0)];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // av5
    public final boolean m() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.c.h;
    }
}
