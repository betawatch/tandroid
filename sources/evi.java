// default package

import java.util.AbstractMap;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class evi extends osi {
    public final /* synthetic */ xig h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public evi(xig xigVar) {
        super((byte) 3);
        this.h = xigVar;
    }

    @Override // java.util.List
    public final /* synthetic */ Object get(int i) {
        xig xigVar = this.h;
        nli.a(i, xigVar.r ? 1 : 0);
        int i2 = i << 1;
        Object[] objArr = xigVar.n;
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
