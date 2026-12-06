// default package

import java.util.AbstractMap;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class rsd extends tpd {
    public final /* synthetic */ vsd h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rsd(vsd vsdVar) {
        super((byte) 1);
        this.h = vsdVar;
    }

    @Override // java.util.List
    public final /* synthetic */ Object get(int i) {
        vsd vsdVar = this.h;
        oif.b(i, vsdVar.r ? 1 : 0);
        int i2 = i << 1;
        Object[] objArr = vsdVar.n;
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
