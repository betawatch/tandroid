// default package

import java.util.AbstractMap;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class cgg extends jcg {
    public final /* synthetic */ hgg h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cgg(hgg hggVar) {
        super((byte) 0);
        this.h = hggVar;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        hgg hggVar = this.h;
        l8i.a(i, hggVar.r ? 1 : 0);
        Object[] objArr = hggVar.n;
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
