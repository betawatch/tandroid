// default package

import java.util.AbstractMap;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ajh extends ghh {
    public final /* synthetic */ gjh r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ajh(gjh gjhVar) {
        super((byte) 5);
        this.r = gjhVar;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        gjh gjhVar = this.r;
        vji.a(i, gjhVar.x);
        Object[] objArr = gjhVar.w;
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
