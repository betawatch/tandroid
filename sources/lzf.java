// default package

import java.util.AbstractMap;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class lzf extends hqf {
    public final /* synthetic */ xzf h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lzf(xzf xzfVar) {
        super((byte) 2);
        this.h = xzfVar;
    }

    @Override // java.util.List
    public final /* synthetic */ Object get(int i) {
        xzf xzfVar = this.h;
        zkf.a(i, xzfVar.r ? 1 : 0);
        Object[] objArr = xzfVar.n;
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
