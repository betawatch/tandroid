// default package

import j$.util.Objects;
import java.util.AbstractMap;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class c1e extends mzd {
    public final /* synthetic */ g1e r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1e(g1e g1eVar) {
        super((byte) 2);
        this.r = g1eVar;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        g1e g1eVar = this.r;
        dzf.a(i, g1eVar.w);
        Object[] objArr = g1eVar.s;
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
