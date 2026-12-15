// default package

import java.util.AbstractMap;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class txf extends dvf {
    public final /* synthetic */ zkd h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public txf(zkd zkdVar) {
        super((byte) 3);
        this.h = zkdVar;
    }

    @Override // java.util.List
    public final /* synthetic */ Object get(int i) {
        zkd zkdVar = this.h;
        njf.a(i, zkdVar.r ? 1 : 0);
        int i2 = i << 1;
        Object[] objArr = zkdVar.n;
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
