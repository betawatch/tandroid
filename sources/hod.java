// default package

import java.util.AbstractMap;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class hod extends lkd {
    public final /* synthetic */ mod h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hod(mod modVar) {
        super((byte) 0);
        this.h = modVar;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        mod modVar = this.h;
        zcf.a(i, modVar.r ? 1 : 0);
        Object[] objArr = modVar.n;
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
