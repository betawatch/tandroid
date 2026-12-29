// default package

import java.util.AbstractMap;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class mlg extends nig {
    public final /* synthetic */ rlg h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mlg(rlg rlgVar) {
        super((byte) 1);
        this.h = rlgVar;
    }

    @Override // java.util.List
    public final /* synthetic */ Object get(int i) {
        rlg rlgVar = this.h;
        ldi.a(i, rlgVar.r ? 1 : 0);
        int i2 = i << 1;
        Object[] objArr = rlgVar.n;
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
