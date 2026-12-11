// default package

import java.util.AbstractMap;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class pwd extends nvd {
    public final /* synthetic */ vwd r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pwd(vwd vwdVar) {
        super((byte) 4);
        this.r = vwdVar;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        dxd dxdVar = this.r.s;
        return new AbstractMap.SimpleImmutableEntry(dxdVar.c.x.get(i), dxdVar.d.get(i));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.r.s.d.size();
    }
}
