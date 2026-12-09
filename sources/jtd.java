// default package

import java.util.AbstractMap;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class jtd extends mqd {
    public final /* synthetic */ ntd h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jtd(ntd ntdVar) {
        super((byte) 1);
        this.h = ntdVar;
    }

    @Override // java.util.List
    public final /* synthetic */ Object get(int i) {
        ntd ntdVar = this.h;
        qjf.a(i, ntdVar.r ? 1 : 0);
        int i2 = i << 1;
        Object[] objArr = ntdVar.n;
        Object obj = objArr[i2];
        obj.getClass();
        Object obj2 = objArr[i2 + 1];
        obj2.getClass();
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.h.r ? 1 : 0;
    }
}
