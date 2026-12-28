// default package

import java.util.AbstractCollection;
import java.util.Iterator;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class n16 extends zr4 {
    public final /* synthetic */ AbstractCollection a;
    public final /* synthetic */ cs8 b;

    public n16(AbstractCollection abstractCollection, cs8 cs8Var) {
        this.a = abstractCollection;
        this.b = cs8Var;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        Iterator it = this.a.iterator();
        it.getClass();
        return new o16(it, this.b);
    }
}
