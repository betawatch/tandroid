// default package

import java.util.AbstractMap;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class nvf extends wsf {
    public final /* synthetic */ sid h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nvf(sid sidVar) {
        super((byte) 3);
        this.h = sidVar;
    }

    @Override // java.util.List
    public final /* synthetic */ Object get(int i) {
        sid sidVar = this.h;
        fhf.a(i, sidVar.r ? 1 : 0);
        int i2 = i << 1;
        Object[] objArr = sidVar.n;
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
