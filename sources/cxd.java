// default package

import java.util.AbstractMap;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class cxd extends gtd {
    public final /* synthetic */ hxd h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cxd(hxd hxdVar) {
        super((byte) 0);
        this.h = hxdVar;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        hxd hxdVar = this.h;
        dmf.a(i, hxdVar.r ? 1 : 0);
        Object[] objArr = hxdVar.n;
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
