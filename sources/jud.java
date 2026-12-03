// default package

import java.util.AbstractMap;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
