// default package

import java.util.AbstractCollection;
import java.util.Iterator;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class d76 extends wv4 {
    public final /* synthetic */ AbstractCollection a;
    public final /* synthetic */ nz8 b;

    public d76(AbstractCollection abstractCollection, nz8 nz8Var) {
        this.a = abstractCollection;
        this.b = nz8Var;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        Iterator it = this.a.iterator();
        it.getClass();
        return new e76(it, this.b);
    }
}
