// default package

import java.util.AbstractMap;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class f2e extends d1e {
    public final /* synthetic */ l2e r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f2e(l2e l2eVar) {
        super((byte) 4);
        this.r = l2eVar;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        t2e t2eVar = this.r.s;
        return new AbstractMap.SimpleImmutableEntry(t2eVar.c.x.get(i), t2eVar.d.get(i));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.r.s.d.size();
    }
}
