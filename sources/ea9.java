// default package

import j$.util.Objects;
import java.util.AbstractMap;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ea9 extends xp5 {
    public final /* synthetic */ fa9 c;

    public ea9(fa9 fa9Var) {
        this.c = fa9Var;
    }

    @Override // java.util.List
    public final Object get(int i) {
        fa9 fa9Var = this.c;
        d7i.j(i, fa9Var.h);
        Object[] objArr = fa9Var.e;
        int i2 = i << 1;
        boolean z = fa9Var.f;
        Object obj = objArr[i2 + (z ? 1 : 0)];
        Objects.requireNonNull(obj);
        Object obj2 = objArr[i2 + (!z ? 1 : 0)];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // tp5
    public final boolean m() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.c.h;
    }
}
