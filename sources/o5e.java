// default package

import java.util.AbstractMap;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class o5e extends q2e {
    public final /* synthetic */ t5e h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o5e(t5e t5eVar) {
        super((byte) 1);
        this.h = t5eVar;
    }

    @Override // java.util.List
    public final /* synthetic */ Object get(int i) {
        t5e t5eVar = this.h;
        pwf.a(i, t5eVar.r ? 1 : 0);
        int i2 = i << 1;
        Object[] objArr = t5eVar.n;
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
