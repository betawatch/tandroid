// default package

import j$.util.Objects;
import java.util.AbstractMap;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class jkf extends tif {
    public final /* synthetic */ nkf r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jkf(nkf nkfVar) {
        super((byte) 2);
        this.r = nkfVar;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        nkf nkfVar = this.r;
        pih.a(i, nkfVar.w);
        Object[] objArr = nkfVar.s;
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
