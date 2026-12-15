// default package

import java.util.AbstractMap;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class fle extends lje {
    public final /* synthetic */ lle r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fle(lle lleVar) {
        super((byte) 5);
        this.r = lleVar;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        lle lleVar = this.r;
        ohf.a(i, lleVar.x);
        Object[] objArr = lleVar.w;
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
