// default package

import java.util.AbstractMap;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class rie extends xge {
    public final /* synthetic */ xie r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rie(xie xieVar) {
        super((byte) 5);
        this.r = xieVar;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        xie xieVar = this.r;
        zef.a(i, xieVar.x);
        Object[] objArr = xieVar.w;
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
