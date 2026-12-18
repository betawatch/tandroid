// default package

import java.util.AbstractMap;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class qve extends vte {
    public final /* synthetic */ wve r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qve(wve wveVar) {
        super((byte) 5);
        this.r = wveVar;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        wve wveVar = this.r;
        ksf.a(i, wveVar.x);
        Object[] objArr = wveVar.w;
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
