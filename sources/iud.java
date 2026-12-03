// default package

import java.util.AbstractMap;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class iud extends gtd {
    public final /* synthetic */ oud r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iud(oud oudVar) {
        super((byte) 4);
        this.r = oudVar;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        wud wudVar = this.r.s;
        return new AbstractMap.SimpleImmutableEntry(wudVar.c.x.get(i), wudVar.d.get(i));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.r.s.d.size();
    }
}
