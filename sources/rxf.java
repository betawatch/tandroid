// default package

import java.util.AbstractMap;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class rxf extends bvf {
    public final /* synthetic */ xkd h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rxf(xkd xkdVar) {
        super((byte) 3);
        this.h = xkdVar;
    }

    @Override // java.util.List
    public final /* synthetic */ Object get(int i) {
        xkd xkdVar = this.h;
        ljf.a(i, xkdVar.r ? 1 : 0);
        int i2 = i << 1;
        Object[] objArr = xkdVar.n;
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
