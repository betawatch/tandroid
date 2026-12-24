// default package

import java.util.AbstractMap;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class o6e extends u2e {
    public final /* synthetic */ t6e h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o6e(t6e t6eVar) {
        super((byte) 0);
        this.h = t6eVar;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        t6e t6eVar = this.h;
        wwf.a(i, t6eVar.r ? 1 : 0);
        Object[] objArr = t6eVar.n;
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
