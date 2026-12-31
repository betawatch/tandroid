// default package

import java.util.AbstractMap;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class oti extends mki {
    public final /* synthetic */ aui h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oti(aui auiVar) {
        super((byte) 2);
        this.h = auiVar;
    }

    @Override // java.util.List
    public final /* synthetic */ Object get(int i) {
        aui auiVar = this.h;
        xji.a(i, auiVar.r ? 1 : 0);
        Object[] objArr = auiVar.n;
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
