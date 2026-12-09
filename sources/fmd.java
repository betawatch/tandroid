// default package

import j$.util.Objects;
import java.util.AbstractMap;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class fmd extends pkd {
    public final /* synthetic */ jmd r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fmd(jmd jmdVar) {
        super((byte) 2);
        this.r = jmdVar;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        jmd jmdVar = this.r;
        sjf.a(i, jmdVar.w);
        Object[] objArr = jmdVar.s;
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
