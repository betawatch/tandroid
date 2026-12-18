// default package

import java.util.AbstractMap;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class j6g extends fxf {
    public final /* synthetic */ v6g h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j6g(v6g v6gVar) {
        super((byte) 2);
        this.h = v6gVar;
    }

    @Override // java.util.List
    public final /* synthetic */ Object get(int i) {
        v6g v6gVar = this.h;
        lsf.a(i, v6gVar.r ? 1 : 0);
        Object[] objArr = v6gVar.n;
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
