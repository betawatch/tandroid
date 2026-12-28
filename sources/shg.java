// default package

import java.util.AbstractMap;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class shg extends teg {
    public final /* synthetic */ xhg h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public shg(xhg xhgVar) {
        super((byte) 1);
        this.h = xhgVar;
    }

    @Override // java.util.List
    public final /* synthetic */ Object get(int i) {
        xhg xhgVar = this.h;
        u9i.a(i, xhgVar.r ? 1 : 0);
        int i2 = i << 1;
        Object[] objArr = xhgVar.n;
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
