// default package

import j$.util.Objects;
import java.util.AbstractMap;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class uif extends ehf {
    public final /* synthetic */ yif r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uif(yif yifVar) {
        super((byte) 2);
        this.r = yifVar;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        yif yifVar = this.r;
        bhh.a(i, yifVar.w);
        Object[] objArr = yifVar.s;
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
