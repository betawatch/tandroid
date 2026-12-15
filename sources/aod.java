// default package

import j$.util.Objects;
import java.util.AbstractMap;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class aod extends kmd {
    public final /* synthetic */ eod r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aod(eod eodVar) {
        super((byte) 2);
        this.r = eodVar;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        eod eodVar = this.r;
        plf.a(i, eodVar.w);
        Object[] objArr = eodVar.s;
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
