// default package

import java.util.AbstractMap;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class ryd extends oxd {
    public final /* synthetic */ xyd r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ryd(xyd xydVar) {
        super((byte) 4);
        this.r = xydVar;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        fzd fzdVar = this.r.s;
        return new AbstractMap.SimpleImmutableEntry(fzdVar.c.x.get(i), fzdVar.d.get(i));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.r.s.d.size();
    }
}
