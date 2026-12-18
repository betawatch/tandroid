// default package

import java.util.AbstractMap;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class b9e extends z7e {
    public final /* synthetic */ h9e r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b9e(h9e h9eVar) {
        super((byte) 4);
        this.r = h9eVar;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        p9e p9eVar = this.r.s;
        return new AbstractMap.SimpleImmutableEntry(p9eVar.c.x.get(i), p9eVar.d.get(i));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.r.s.d.size();
    }
}
