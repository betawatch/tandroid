// default package

import java.util.AbstractMap;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class bde extends hbe {
    public final /* synthetic */ hde r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bde(hde hdeVar) {
        super((byte) 5);
        this.r = hdeVar;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        hde hdeVar = this.r;
        f9f.a(i, hdeVar.x);
        Object[] objArr = hdeVar.w;
        int i2 = i << 1;
        Object obj = objArr[i2];
        obj.getClass();
        Object obj2 = objArr[i2 + 1];
        obj2.getClass();
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.r.x;
    }
}
