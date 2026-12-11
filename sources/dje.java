// default package

import java.util.AbstractMap;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class dje extends jhe {
    public final /* synthetic */ jje r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dje(jje jjeVar) {
        super((byte) 5);
        this.r = jjeVar;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        jje jjeVar = this.r;
        lff.a(i, jjeVar.x);
        Object[] objArr = jjeVar.w;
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
