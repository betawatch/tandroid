// default package

import j$.util.Objects;
import java.util.AbstractMap;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class uq9 extends t06 {
    public final /* synthetic */ vq9 c;

    public uq9(vq9 vq9Var) {
        this.c = vq9Var;
    }

    @Override // java.util.List
    public final Object get(int i) {
        vq9 vq9Var = this.c;
        i4h.j(i, vq9Var.h);
        Object[] objArr = vq9Var.e;
        int i2 = i << 1;
        boolean z = vq9Var.f;
        Object obj = objArr[i2 + (z ? 1 : 0)];
        Objects.requireNonNull(obj);
        Object obj2 = objArr[i2 + (!z ? 1 : 0)];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // o06
    public final boolean m() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.c.h;
    }
}
