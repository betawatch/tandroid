// default package

import j$.util.Objects;
import java.util.AbstractMap;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class mi9 extends bv5 {
    public final /* synthetic */ ni9 c;

    public mi9(ni9 ni9Var) {
        this.c = ni9Var;
    }

    @Override // java.util.List
    public final Object get(int i) {
        ni9 ni9Var = this.c;
        o7f.j(i, ni9Var.h);
        Object[] objArr = ni9Var.e;
        int i2 = i << 1;
        boolean z = ni9Var.f;
        Object obj = objArr[i2 + (z ? 1 : 0)];
        Objects.requireNonNull(obj);
        Object obj2 = objArr[i2 + (!z ? 1 : 0)];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // vu5
    public final boolean m() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.c.h;
    }
}
