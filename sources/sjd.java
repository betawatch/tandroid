// default package

import j$.util.Objects;
import java.util.AbstractMap;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class sjd extends cid {
    public final /* synthetic */ wjd r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sjd(wjd wjdVar) {
        super((byte) 2);
        this.r = wjdVar;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        wjd wjdVar = this.r;
        cgf.a(i, wjdVar.w);
        Object[] objArr = wjdVar.s;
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
