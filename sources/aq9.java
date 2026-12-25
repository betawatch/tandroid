// default package

import j$.util.Objects;
import java.util.AbstractMap;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class aq9 extends x06 {
    public final /* synthetic */ bq9 c;

    public aq9(bq9 bq9Var) {
        this.c = bq9Var;
    }

    @Override // java.util.List
    public final Object get(int i) {
        bq9 bq9Var = this.c;
        tjf.j(i, bq9Var.h);
        Object[] objArr = bq9Var.e;
        int i2 = i << 1;
        boolean z = bq9Var.f;
        Object obj = objArr[i2 + (z ? 1 : 0)];
        Objects.requireNonNull(obj);
        Object obj2 = objArr[i2 + (!z ? 1 : 0)];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // s06
    public final boolean m() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.c.h;
    }
}
