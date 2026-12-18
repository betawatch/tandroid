// default package

import java.util.AbstractCollection;
import java.util.Iterator;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class f66 extends zu4 {
    public final /* synthetic */ AbstractCollection a;
    public final /* synthetic */ dz8 b;

    public f66(AbstractCollection abstractCollection, dz8 dz8Var) {
        this.a = abstractCollection;
        this.b = dz8Var;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        Iterator it = this.a.iterator();
        it.getClass();
        return new g66(it, this.b);
    }
}
