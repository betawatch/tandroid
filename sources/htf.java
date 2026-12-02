// default package

import java.util.AbstractMap;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class htf extends rqf {
    public final /* synthetic */ ngd h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public htf(ngd ngdVar) {
        super((byte) 3);
        this.h = ngdVar;
    }

    @Override // java.util.List
    public final /* synthetic */ Object get(int i) {
        ngd ngdVar = this.h;
        oef.a(i, ngdVar.r ? 1 : 0);
        int i2 = i << 1;
        Object[] objArr = ngdVar.n;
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
