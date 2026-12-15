// default package

import java.util.AbstractMap;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class uud extends xrd {
    public final /* synthetic */ yud h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uud(yud yudVar) {
        super((byte) 1);
        this.h = yudVar;
    }

    @Override // java.util.List
    public final /* synthetic */ Object get(int i) {
        yud yudVar = this.h;
        clf.a(i, yudVar.r ? 1 : 0);
        int i2 = i << 1;
        Object[] objArr = yudVar.n;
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
