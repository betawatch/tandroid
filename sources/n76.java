// default package

import java.util.AbstractCollection;
import java.util.Iterator;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class n76 extends dw4 {
    public final /* synthetic */ AbstractCollection a;
    public final /* synthetic */ q09 b;

    public n76(AbstractCollection abstractCollection, q09 q09Var) {
        this.a = abstractCollection;
        this.b = q09Var;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        Iterator it = this.a.iterator();
        it.getClass();
        return new o76(it, this.b);
    }
}
