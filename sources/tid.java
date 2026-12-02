// default package

import j$.util.Objects;
import java.util.AbstractMap;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class tid extends dhd {
    public final /* synthetic */ xid r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tid(xid xidVar) {
        super((byte) 2);
        this.r = xidVar;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        xid xidVar = this.r;
        cff.a(i, xidVar.w);
        Object[] objArr = xidVar.s;
        int i2 = i << 1;
        Object obj = objArr[i2];
        Objects.requireNonNull(obj);
        Object obj2 = objArr[i2 + 1];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.r.w;
    }
}
