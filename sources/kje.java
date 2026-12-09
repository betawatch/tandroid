// default package

import java.util.AbstractMap;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class kje extends qhe {
    public final /* synthetic */ qje r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kje(qje qjeVar) {
        super((byte) 5);
        this.r = qjeVar;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        qje qjeVar = this.r;
        tff.a(i, qjeVar.x);
        Object[] objArr = qjeVar.w;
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
