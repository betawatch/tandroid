// default package

import java.util.AbstractMap;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class jud extends htd {
    public final /* synthetic */ pud r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jud(pud pudVar) {
        super((byte) 4);
        this.r = pudVar;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        xud xudVar = this.r.s;
        return new AbstractMap.SimpleImmutableEntry(xudVar.c.x.get(i), xudVar.d.get(i));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.r.s.d.size();
    }
}
