// default package

import java.util.AbstractMap;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class mbh extends s9h {
    public final /* synthetic */ sbh r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mbh(sbh sbhVar) {
        super((byte) 5);
        this.r = sbhVar;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        sbh sbhVar = this.r;
        f9i.a(i, sbhVar.x);
        Object[] objArr = sbhVar.w;
        int i2 = i << 1;
        Object obj = objArr[i2];
        obj.getClass();
        Object obj2 = objArr[i2 + 1];
        obj2.getClass();
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.r.x;
    }
}
