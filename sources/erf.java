// default package

import java.util.AbstractMap;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class erf extends oof {
    public final /* synthetic */ ked h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public erf(ked kedVar) {
        super((byte) 3);
        this.h = kedVar;
    }

    @Override // java.util.List
    public final /* synthetic */ Object get(int i) {
        ked kedVar = this.h;
        icf.a(i, kedVar.r ? 1 : 0);
        int i2 = i << 1;
        Object[] objArr = kedVar.n;
        Object obj = objArr[i2];
        obj.getClass();
        Object obj2 = objArr[i2 + 1];
        obj2.getClass();
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.h.r ? 1 : 0;
    }
}
