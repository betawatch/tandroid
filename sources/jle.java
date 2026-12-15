// default package

import java.util.AbstractMap;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class jle extends pje {
    public final /* synthetic */ ple r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jle(ple pleVar) {
        super((byte) 5);
        this.r = pleVar;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        ple pleVar = this.r;
        shf.a(i, pleVar.x);
        Object[] objArr = pleVar.w;
        int i2 = i << 1;
        Object obj = objArr[i2];
        obj.getClass();
        Object obj2 = objArr[i2 + 1];
        obj2.getClass();
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.r.x;
    }
}
