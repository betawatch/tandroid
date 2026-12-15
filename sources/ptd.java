// default package

import java.util.AbstractMap;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class ptd extends upd {
    public final /* synthetic */ utd h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ptd(utd utdVar) {
        super((byte) 0);
        this.h = utdVar;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        utd utdVar = this.h;
        vif.a(i, utdVar.r ? 1 : 0);
        Object[] objArr = utdVar.n;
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
