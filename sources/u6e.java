// default package

import java.util.AbstractMap;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class u6e extends v3e {
    public final /* synthetic */ z6e h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u6e(z6e z6eVar) {
        super((byte) 1);
        this.h = z6eVar;
    }

    @Override // java.util.List
    public final /* synthetic */ Object get(int i) {
        z6e z6eVar = this.h;
        uxf.a(i, z6eVar.r ? 1 : 0);
        int i2 = i << 1;
        Object[] objArr = z6eVar.n;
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
