// default package

import java.util.AbstractMap;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class jii extends g9i {
    public final /* synthetic */ vii h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jii(vii viiVar) {
        super((byte) 2);
        this.h = viiVar;
    }

    @Override // java.util.List
    public final /* synthetic */ Object get(int i) {
        vii viiVar = this.h;
        v5i.a(i, viiVar.r ? 1 : 0);
        Object[] objArr = viiVar.n;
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
