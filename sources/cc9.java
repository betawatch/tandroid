// default package

import j$.util.Objects;
import java.util.AbstractMap;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class cc9 extends kq5 {
    public final /* synthetic */ dc9 c;

    public cc9(dc9 dc9Var) {
        this.c = dc9Var;
    }

    @Override // java.util.List
    public final Object get(int i) {
        dc9 dc9Var = this.c;
        kze.j(i, dc9Var.h);
        Object[] objArr = dc9Var.e;
        int i2 = i << 1;
        boolean z = dc9Var.f;
        Object obj = objArr[i2 + (z ? 1 : 0)];
        Objects.requireNonNull(obj);
        Object obj2 = objArr[i2 + (!z ? 1 : 0)];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // eq5
    public final boolean m() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.c.h;
    }
}
