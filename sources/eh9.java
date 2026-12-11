// default package

import j$.util.Objects;
import java.util.AbstractMap;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class eh9 extends bu5 {
    public final /* synthetic */ fh9 c;

    public eh9(fh9 fh9Var) {
        this.c = fh9Var;
    }

    @Override // java.util.List
    public final Object get(int i) {
        fh9 fh9Var = this.c;
        g5f.j(i, fh9Var.h);
        Object[] objArr = fh9Var.e;
        int i2 = i << 1;
        boolean z = fh9Var.f;
        Object obj = objArr[i2 + (z ? 1 : 0)];
        Objects.requireNonNull(obj);
        Object obj2 = objArr[i2 + (!z ? 1 : 0)];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // vt5
    public final boolean m() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.c.h;
    }
}
