// default package

import java.util.AbstractMap;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class owg extends mvg {
    public final /* synthetic */ uwg r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public owg(uwg uwgVar) {
        super((byte) 4);
        this.r = uwgVar;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        bxg bxgVar = this.r.s;
        return new AbstractMap.SimpleImmutableEntry(bxgVar.c.x.get(i), bxgVar.d.get(i));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.r.s.d.size();
    }
}
