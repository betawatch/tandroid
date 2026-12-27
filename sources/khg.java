// default package

import java.util.AbstractMap;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class khg extends qfg {
    public final /* synthetic */ qhg r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public khg(qhg qhgVar) {
        super((byte) 5);
        this.r = qhgVar;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        qhg qhgVar = this.r;
        ieh.a(i, qhgVar.x);
        Object[] objArr = qhgVar.w;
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
