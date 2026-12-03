// default package

import java.util.AbstractMap;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class ipd extends mld {
    public final /* synthetic */ npd h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ipd(npd npdVar) {
        super((byte) 0);
        this.h = npdVar;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        npd npdVar = this.h;
        aef.a(i, npdVar.r ? 1 : 0);
        Object[] objArr = npdVar.n;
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
