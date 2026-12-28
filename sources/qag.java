// default package

import j$.util.Objects;
import java.util.AbstractMap;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class qag extends a9g {
    public final /* synthetic */ uag r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qag(uag uagVar) {
        super((byte) 2);
        this.r = uagVar;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        uag uagVar = this.r;
        v9i.a(i, uagVar.w);
        Object[] objArr = uagVar.s;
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
