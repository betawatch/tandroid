// default package

import j$.util.Objects;
import java.util.AbstractMap;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class sid extends chd {
    public final /* synthetic */ wid r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sid(wid widVar) {
        super((byte) 2);
        this.r = widVar;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        wid widVar = this.r;
        bff.a(i, widVar.w);
        Object[] objArr = widVar.s;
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
