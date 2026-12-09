// default package

import j$.util.Objects;
import java.util.AbstractMap;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class nh9 extends cu5 {
    public final /* synthetic */ oh9 c;

    public nh9(oh9 oh9Var) {
        this.c = oh9Var;
    }

    @Override // java.util.List
    public final Object get(int i) {
        oh9 oh9Var = this.c;
        p5f.j(i, oh9Var.h);
        Object[] objArr = oh9Var.e;
        int i2 = i << 1;
        boolean z = oh9Var.f;
        Object obj = objArr[i2 + (z ? 1 : 0)];
        Objects.requireNonNull(obj);
        Object obj2 = objArr[i2 + (!z ? 1 : 0)];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // wt5
    public final boolean m() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.c.h;
    }
}
