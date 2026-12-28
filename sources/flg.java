// default package

import java.util.AbstractMap;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class flg extends dkg {
    public final /* synthetic */ llg r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public flg(llg llgVar) {
        super((byte) 4);
        this.r = llgVar;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        tlg tlgVar = this.r.s;
        return new AbstractMap.SimpleImmutableEntry(tlgVar.c.x.get(i), tlgVar.d.get(i));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.r.s.d.size();
    }
}
