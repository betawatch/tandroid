// default package

import java.util.AbstractMap;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class and extends dkd {
    public final /* synthetic */ fnd h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public and(fnd fndVar) {
        super((byte) 1);
        this.h = fndVar;
    }

    @Override // java.util.List
    public final /* synthetic */ Object get(int i) {
        fnd fndVar = this.h;
        acf.a(i, fndVar.r ? 1 : 0);
        int i2 = i << 1;
        Object[] objArr = fndVar.n;
        Object obj = objArr[i2];
        obj.getClass();
        Object obj2 = objArr[i2 + 1];
        obj2.getClass();
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.h.r ? 1 : 0;
    }
}
