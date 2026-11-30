// default package

import java.util.AbstractMap;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class fsd extends drd {
    public final /* synthetic */ lsd r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fsd(lsd lsdVar) {
        super((byte) 4);
        this.r = lsdVar;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        tsd tsdVar = this.r.s;
        return new AbstractMap.SimpleImmutableEntry(tsdVar.c.x.get(i), tsdVar.d.get(i));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.r.s.d.size();
    }
}
