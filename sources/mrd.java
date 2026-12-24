// default package

import j$.util.Objects;
import java.util.AbstractMap;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class mrd extends wpd {
    public final /* synthetic */ qrd r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mrd(qrd qrdVar) {
        super((byte) 2);
        this.r = qrdVar;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        qrd qrdVar = this.r;
        xof.a(i, qrdVar.w);
        Object[] objArr = qrdVar.s;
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
