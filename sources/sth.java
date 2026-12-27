// default package

import java.util.AbstractMap;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class sth extends crh {
    public final /* synthetic */ hhf h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sth(hhf hhfVar) {
        super((byte) 3);
        this.h = hhfVar;
    }

    @Override // java.util.List
    public final /* synthetic */ Object get(int i) {
        hhf hhfVar = this.h;
        qhh.a(i, hhfVar.r ? 1 : 0);
        int i2 = i << 1;
        Object[] objArr = hhfVar.n;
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
