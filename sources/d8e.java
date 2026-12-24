// default package

import java.util.AbstractMap;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class d8e extends e5e {
    public final /* synthetic */ i8e h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d8e(i8e i8eVar) {
        super((byte) 1);
        this.h = i8eVar;
    }

    @Override // java.util.List
    public final /* synthetic */ Object get(int i) {
        i8e i8eVar = this.h;
        czf.a(i, i8eVar.r ? 1 : 0);
        int i2 = i << 1;
        Object[] objArr = i8eVar.n;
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
