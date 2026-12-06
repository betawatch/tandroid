// default package

import j$.util.Objects;
import java.util.AbstractMap;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class mld extends wjd {
    public final /* synthetic */ qld r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mld(qld qldVar) {
        super((byte) 2);
        this.r = qldVar;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        qld qldVar = this.r;
        xif.a(i, qldVar.w);
        Object[] objArr = qldVar.s;
        int i2 = i << 1;
        Object obj = objArr[i2];
        Objects.requireNonNull(obj);
        Object obj2 = objArr[i2 + 1];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.r.w;
    }
}
