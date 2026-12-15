// default package

import j$.util.Objects;
import java.util.AbstractMap;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class eod extends omd {
    public final /* synthetic */ iod r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eod(iod iodVar) {
        super((byte) 2);
        this.r = iodVar;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        iod iodVar = this.r;
        tlf.a(i, iodVar.w);
        Object[] objArr = iodVar.s;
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
