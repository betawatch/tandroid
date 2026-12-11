// default package

import java.util.AbstractMap;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class dtd extends fqd {
    public final /* synthetic */ htd h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dtd(htd htdVar) {
        super((byte) 1);
        this.h = htdVar;
    }

    @Override // java.util.List
    public final /* synthetic */ Object get(int i) {
        htd htdVar = this.h;
        ijf.a(i, htdVar.r ? 1 : 0);
        int i2 = i << 1;
        Object[] objArr = htdVar.n;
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
