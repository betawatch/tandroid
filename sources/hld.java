// default package

import j$.util.Objects;
import java.util.AbstractMap;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class hld extends qjd {
    public final /* synthetic */ lld r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hld(lld lldVar) {
        super((byte) 2);
        this.r = lldVar;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        lld lldVar = this.r;
        rif.a(i, lldVar.w);
        Object[] objArr = lldVar.s;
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
