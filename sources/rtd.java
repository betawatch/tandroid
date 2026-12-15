// default package

import java.util.AbstractMap;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class rtd extends wpd {
    public final /* synthetic */ wtd h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rtd(wtd wtdVar) {
        super((byte) 0);
        this.h = wtdVar;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        wtd wtdVar = this.h;
        xif.a(i, wtdVar.r ? 1 : 0);
        Object[] objArr = wtdVar.n;
        int i2 = i << 1;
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
