// default package

import j$.util.Objects;
import java.util.AbstractMap;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class sb9 extends op5 {
    public final /* synthetic */ tb9 c;

    public sb9(tb9 tb9Var) {
        this.c = tb9Var;
    }

    @Override // java.util.List
    public final Object get(int i) {
        tb9 tb9Var = this.c;
        yye.j(i, tb9Var.h);
        Object[] objArr = tb9Var.e;
        int i2 = i << 1;
        boolean z = tb9Var.f;
        Object obj = objArr[i2 + (z ? 1 : 0)];
        Objects.requireNonNull(obj);
        Object obj2 = objArr[i2 + (!z ? 1 : 0)];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // ip5
    public final boolean m() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.c.h;
    }
}
