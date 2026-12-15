// default package

import j$.util.Objects;
import java.util.AbstractMap;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class cod extends mmd {
    public final /* synthetic */ god r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cod(god godVar) {
        super((byte) 2);
        this.r = godVar;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        god godVar = this.r;
        rlf.a(i, godVar.w);
        Object[] objArr = godVar.s;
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
