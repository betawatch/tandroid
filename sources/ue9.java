// default package

import j$.util.Objects;
import java.util.AbstractMap;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class ue9 extends js5 {
    public final /* synthetic */ ve9 c;

    public ue9(ve9 ve9Var) {
        this.c = ve9Var;
    }

    @Override // java.util.List
    public final Object get(int i) {
        ve9 ve9Var = this.c;
        w2f.j(i, ve9Var.h);
        Object[] objArr = ve9Var.e;
        int i2 = i << 1;
        boolean z = ve9Var.f;
        Object obj = objArr[i2 + (z ? 1 : 0)];
        Objects.requireNonNull(obj);
        Object obj2 = objArr[i2 + (!z ? 1 : 0)];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // ds5
    public final boolean m() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.c.h;
    }
}
