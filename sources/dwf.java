// default package

import java.util.AbstractMap;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class dwf extends zmf {
    public final /* synthetic */ pwf h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dwf(pwf pwfVar) {
        super((byte) 2);
        this.h = pwfVar;
    }

    @Override // java.util.List
    public final /* synthetic */ Object get(int i) {
        pwf pwfVar = this.h;
        thf.a(i, pwfVar.r ? 1 : 0);
        Object[] objArr = pwfVar.n;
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
