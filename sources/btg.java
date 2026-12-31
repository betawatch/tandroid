// default package

import java.util.AbstractMap;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class btg extends dqg {
    public final /* synthetic */ gtg h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public btg(gtg gtgVar) {
        super((byte) 1);
        this.h = gtgVar;
    }

    @Override // java.util.List
    public final /* synthetic */ Object get(int i) {
        gtg gtgVar = this.h;
        hmi.a(i, gtgVar.r ? 1 : 0);
        int i2 = i << 1;
        Object[] objArr = gtgVar.n;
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
