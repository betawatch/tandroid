// default package

import java.util.AbstractMap;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class dwd extends bvd {
    public final /* synthetic */ jwd r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dwd(jwd jwdVar) {
        super((byte) 4);
        this.r = jwdVar;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        rwd rwdVar = this.r.s;
        return new AbstractMap.SimpleImmutableEntry(rwdVar.c.x.get(i), rwdVar.d.get(i));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.r.s.d.size();
    }
}
