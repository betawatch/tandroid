// default package

import j$.util.Objects;
import java.util.AbstractMap;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class oyd extends ywd {
    public final /* synthetic */ syd r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oyd(syd sydVar) {
        super((byte) 2);
        this.r = sydVar;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        syd sydVar = this.r;
        qwf.a(i, sydVar.w);
        Object[] objArr = sydVar.s;
        int i2 = i << 1;
        Object obj = objArr[i2];
        Objects.requireNonNull(obj);
        Object obj2 = objArr[i2 + 1];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.r.w;
    }
}
