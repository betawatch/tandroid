// default package

import java.util.AbstractMap;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
