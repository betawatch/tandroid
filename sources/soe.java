// default package

import java.util.AbstractMap;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class soe extends yme {
    public final /* synthetic */ yoe r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public soe(yoe yoeVar) {
        super((byte) 5);
        this.r = yoeVar;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        yoe yoeVar = this.r;
        ykf.a(i, yoeVar.x);
        Object[] objArr = yoeVar.w;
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
