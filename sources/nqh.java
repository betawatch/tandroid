// default package

import java.util.AbstractMap;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class nqh extends jhh {
    public final /* synthetic */ zqh h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nqh(zqh zqhVar) {
        super((byte) 2);
        this.h = zqhVar;
    }

    @Override // java.util.List
    public final /* synthetic */ Object get(int i) {
        zqh zqhVar = this.h;
        wch.a(i, zqhVar.r ? 1 : 0);
        Object[] objArr = zqhVar.n;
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
