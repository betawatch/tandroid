// default package

import java.util.AbstractMap;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class cvf extends lsf {
    public final /* synthetic */ hid h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cvf(hid hidVar) {
        super((byte) 3);
        this.h = hidVar;
    }

    @Override // java.util.List
    public final /* synthetic */ Object get(int i) {
        hid hidVar = this.h;
        ngf.a(i, hidVar.r ? 1 : 0);
        int i2 = i << 1;
        Object[] objArr = hidVar.n;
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
