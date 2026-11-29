// default package

import java.util.AbstractMap;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class iof extends fff {
    public final /* synthetic */ uof h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iof(uof uofVar) {
        super((byte) 2);
        this.h = uofVar;
    }

    @Override // java.util.List
    public final /* synthetic */ Object get(int i) {
        uof uofVar = this.h;
        s9f.a(i, uofVar.r ? 1 : 0);
        Object[] objArr = uofVar.n;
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
