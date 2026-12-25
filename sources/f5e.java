// default package

import java.util.AbstractMap;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class f5e extends l1e {
    public final /* synthetic */ k5e h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f5e(k5e k5eVar) {
        super((byte) 0);
        this.h = k5eVar;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        k5e k5eVar = this.h;
        pvf.a(i, k5eVar.r ? 1 : 0);
        Object[] objArr = k5eVar.n;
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
