// default package

import java.util.AbstractMap;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class pde extends vbe {
    public final /* synthetic */ vde r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pde(vde vdeVar) {
        super((byte) 5);
        this.r = vdeVar;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        vde vdeVar = this.r;
        r9f.a(i, vdeVar.x);
        Object[] objArr = vdeVar.w;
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
