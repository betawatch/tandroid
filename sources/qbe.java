// default package

import java.util.AbstractMap;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class qbe extends oae {
    public final /* synthetic */ wbe r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qbe(wbe wbeVar) {
        super((byte) 4);
        this.r = wbeVar;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        ece eceVar = this.r.s;
        return new AbstractMap.SimpleImmutableEntry(eceVar.c.x.get(i), eceVar.d.get(i));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.r.s.d.size();
    }
}
