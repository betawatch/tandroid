// default package

import java.util.AbstractMap;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class ord extends snd {
    public final /* synthetic */ trd h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ord(trd trdVar) {
        super((byte) 0);
        this.h = trdVar;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        trd trdVar = this.h;
        qgf.a(i, trdVar.r ? 1 : 0);
        Object[] objArr = trdVar.n;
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
