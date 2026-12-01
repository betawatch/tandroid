// default package

import j$.util.Objects;
import java.util.AbstractMap;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class ee9 extends or5 {
    public final /* synthetic */ fe9 c;

    public ee9(fe9 fe9Var) {
        this.c = fe9Var;
    }

    @Override // java.util.List
    public final Object get(int i) {
        fe9 fe9Var = this.c;
        y1f.j(i, fe9Var.h);
        Object[] objArr = fe9Var.e;
        int i2 = i << 1;
        boolean z = fe9Var.f;
        Object obj = objArr[i2 + (z ? 1 : 0)];
        Objects.requireNonNull(obj);
        Object obj2 = objArr[i2 + (!z ? 1 : 0)];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // ir5
    public final boolean m() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.c.h;
    }
}
