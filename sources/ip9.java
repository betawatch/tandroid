// default package

import j$.util.Objects;
import java.util.AbstractMap;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class ip9 extends uz5 {
    public final /* synthetic */ jp9 c;

    public ip9(jp9 jp9Var) {
        this.c = jp9Var;
    }

    @Override // java.util.List
    public final Object get(int i) {
        jp9 jp9Var = this.c;
        nif.j(i, jp9Var.h);
        Object[] objArr = jp9Var.e;
        int i2 = i << 1;
        boolean z = jp9Var.f;
        Object obj = objArr[i2 + (z ? 1 : 0)];
        Objects.requireNonNull(obj);
        Object obj2 = objArr[i2 + (!z ? 1 : 0)];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // pz5
    public final boolean m() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.c.h;
    }
}
