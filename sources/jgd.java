// default package

import j$.util.Objects;
import java.util.AbstractMap;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class jgd extends ted {
    public final /* synthetic */ ngd r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jgd(ngd ngdVar) {
        super((byte) 2);
        this.r = ngdVar;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        ngd ngdVar = this.r;
        ocf.a(i, ngdVar.w);
        Object[] objArr = ngdVar.s;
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
