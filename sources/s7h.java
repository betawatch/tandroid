// default package

import java.util.AbstractMap;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class s7h extends y5h {
    public final /* synthetic */ y7h r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s7h(y7h y7hVar) {
        super((byte) 5);
        this.r = y7hVar;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        y7h y7hVar = this.r;
        t5i.a(i, y7hVar.x);
        Object[] objArr = y7hVar.w;
        int i2 = i << 1;
        Object obj = objArr[i2];
        obj.getClass();
        Object obj2 = objArr[i2 + 1];
        obj2.getClass();
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.r.x;
    }
}
