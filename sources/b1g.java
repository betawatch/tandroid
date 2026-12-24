// default package

import java.util.AbstractMap;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class b1g extends lyf {
    public final /* synthetic */ hod h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b1g(hod hodVar) {
        super((byte) 3);
        this.h = hodVar;
    }

    @Override // java.util.List
    public final /* synthetic */ Object get(int i) {
        hod hodVar = this.h;
        mmf.a(i, hodVar.r ? 1 : 0);
        int i2 = i << 1;
        Object[] objArr = hodVar.n;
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
