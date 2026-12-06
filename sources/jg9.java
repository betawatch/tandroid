// default package

import j$.util.Objects;
import java.util.AbstractMap;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class jg9 extends ys5 {
    public final /* synthetic */ kg9 c;

    public jg9(kg9 kg9Var) {
        this.c = kg9Var;
    }

    @Override // java.util.List
    public final Object get(int i) {
        kg9 kg9Var = this.c;
        u4f.j(i, kg9Var.h);
        Object[] objArr = kg9Var.e;
        int i2 = i << 1;
        boolean z = kg9Var.f;
        Object obj = objArr[i2 + (z ? 1 : 0)];
        Objects.requireNonNull(obj);
        Object obj2 = objArr[i2 + (!z ? 1 : 0)];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // ss5
    public final boolean m() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.c.h;
    }
}
