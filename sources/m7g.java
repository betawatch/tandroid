// default package

import java.util.AbstractMap;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class m7g extends jyf {
    public final /* synthetic */ y7g h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m7g(y7g y7gVar) {
        super((byte) 2);
        this.h = y7gVar;
    }

    @Override // java.util.List
    public final /* synthetic */ Object get(int i) {
        y7g y7gVar = this.h;
        qtf.a(i, y7gVar.r ? 1 : 0);
        Object[] objArr = y7gVar.n;
        int i2 = i << 1;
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
