// default package

import java.util.AbstractMap;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class dsh extends nph {
    public final /* synthetic */ sff h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dsh(sff sffVar) {
        super((byte) 3);
        this.h = sffVar;
    }

    @Override // java.util.List
    public final /* synthetic */ Object get(int i) {
        sff sffVar = this.h;
        egh.a(i, sffVar.r ? 1 : 0);
        int i2 = i << 1;
        Object[] objArr = sffVar.n;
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
