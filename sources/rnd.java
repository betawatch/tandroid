// default package

import j$.util.Objects;
import java.util.AbstractMap;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class rnd extends bmd {
    public final /* synthetic */ vnd r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rnd(vnd vndVar) {
        super((byte) 2);
        this.r = vndVar;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        vnd vndVar = this.r;
        flf.a(i, vndVar.w);
        Object[] objArr = vndVar.s;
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
