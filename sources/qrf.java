// default package

import java.util.AbstractMap;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class qrf extends nif {
    public final /* synthetic */ csf h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qrf(csf csfVar) {
        super((byte) 2);
        this.h = csfVar;
    }

    @Override // java.util.List
    public final /* synthetic */ Object get(int i) {
        csf csfVar = this.h;
        ddf.a(i, csfVar.r ? 1 : 0);
        Object[] objArr = csfVar.n;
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
