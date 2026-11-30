// default package

import java.util.AbstractMap;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class nqd extends lpd {
    public final /* synthetic */ tqd r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nqd(tqd tqdVar) {
        super((byte) 4);
        this.r = tqdVar;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        brd brdVar = this.r.s;
        return new AbstractMap.SimpleImmutableEntry(brdVar.c.x.get(i), brdVar.d.get(i));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.r.s.d.size();
    }
}
