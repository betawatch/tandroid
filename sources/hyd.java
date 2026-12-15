// default package

import java.util.AbstractMap;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class hyd extends exd {
    public final /* synthetic */ nyd r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hyd(nyd nydVar) {
        super((byte) 4);
        this.r = nydVar;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        vyd vydVar = this.r.s;
        return new AbstractMap.SimpleImmutableEntry(vydVar.c.x.get(i), vydVar.d.get(i));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.r.s.d.size();
    }
}
