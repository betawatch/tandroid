// default package

import java.util.AbstractMap;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class iae extends f9e {
    public final /* synthetic */ oae r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iae(oae oaeVar) {
        super((byte) 4);
        this.r = oaeVar;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        wae waeVar = this.r.s;
        return new AbstractMap.SimpleImmutableEntry(waeVar.c.x.get(i), waeVar.d.get(i));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.r.s.d.size();
    }
}
