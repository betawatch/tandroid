// default package

import java.util.AbstractCollection;
import java.util.Iterator;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class f76 extends xv4 {
    public final /* synthetic */ AbstractCollection a;
    public final /* synthetic */ n09 b;

    public f76(AbstractCollection abstractCollection, n09 n09Var) {
        this.a = abstractCollection;
        this.b = n09Var;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        Iterator it = this.a.iterator();
        it.getClass();
        return new g76(it, this.b);
    }
}
