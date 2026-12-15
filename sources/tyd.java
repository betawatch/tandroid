// default package

import java.util.AbstractMap;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class tyd extends qxd {
    public final /* synthetic */ zyd r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tyd(zyd zydVar) {
        super((byte) 4);
        this.r = zydVar;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        hzd hzdVar = this.r.s;
        return new AbstractMap.SimpleImmutableEntry(hzdVar.c.x.get(i), hzdVar.d.get(i));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.r.s.d.size();
    }
}
