// default package

import java.util.AbstractMap;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
