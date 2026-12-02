// default package

import java.util.AbstractMap;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class ktd extends hsd {
    public final /* synthetic */ qtd r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ktd(qtd qtdVar) {
        super((byte) 4);
        this.r = qtdVar;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        ytd ytdVar = this.r.s;
        return new AbstractMap.SimpleImmutableEntry(ytdVar.c.x.get(i), ytdVar.d.get(i));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.r.s.d.size();
    }
}
