// default package

import java.util.AbstractMap;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class hpd extends lld {
    public final /* synthetic */ mpd h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hpd(mpd mpdVar) {
        super((byte) 0);
        this.h = mpdVar;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        mpd mpdVar = this.h;
        zdf.a(i, mpdVar.r ? 1 : 0);
        Object[] objArr = mpdVar.n;
        int i2 = i << 1;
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
