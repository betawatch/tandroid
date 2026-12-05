// default package

import java.util.AbstractMap;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class mie extends sge {
    public final /* synthetic */ sie r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mie(sie sieVar) {
        super((byte) 5);
        this.r = sieVar;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        sie sieVar = this.r;
        tef.a(i, sieVar.x);
        Object[] objArr = sieVar.w;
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
