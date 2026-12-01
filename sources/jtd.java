// default package

import java.util.AbstractMap;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class jtd extends gsd {
    public final /* synthetic */ ptd r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jtd(ptd ptdVar) {
        super((byte) 4);
        this.r = ptdVar;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        xtd xtdVar = this.r.s;
        return new AbstractMap.SimpleImmutableEntry(xtdVar.c.x.get(i), xtdVar.d.get(i));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.r.s.d.size();
    }
}
