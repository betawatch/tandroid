// default package

import j$.util.Objects;
import java.util.AbstractMap;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class ar9 extends b16 {
    public final /* synthetic */ br9 c;

    public ar9(br9 br9Var) {
        this.c = br9Var;
    }

    @Override // java.util.List
    public final Object get(int i) {
        br9 br9Var = this.c;
        alf.j(i, br9Var.h);
        Object[] objArr = br9Var.e;
        int i2 = i << 1;
        boolean z = br9Var.f;
        Object obj = objArr[i2 + (z ? 1 : 0)];
        Objects.requireNonNull(obj);
        Object obj2 = objArr[i2 + (!z ? 1 : 0)];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // w06
    public final boolean m() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.c.h;
    }
}
