// default package

import java.util.AbstractCollection;
import java.util.Iterator;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class o16 extends as4 {
    public final /* synthetic */ AbstractCollection a;
    public final /* synthetic */ ut8 b;

    public o16(AbstractCollection abstractCollection, ut8 ut8Var) {
        this.a = abstractCollection;
        this.b = ut8Var;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        Iterator it = this.a.iterator();
        it.getClass();
        return new p16(it, this.b);
    }
}
