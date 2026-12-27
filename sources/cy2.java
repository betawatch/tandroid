// default package

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class cy2 implements lqa {
    public final AtomicReference a;

    public cy2(uqa uqaVar) {
        this.a = new AtomicReference(uqaVar);
    }

    @Override // lqa
    public final Iterator iterator() {
        lqa lqaVar = (lqa) this.a.getAndSet(null);
        if (lqaVar != null) {
            return lqaVar.iterator();
        }
        dld.b("This sequence can be consumed only once.");
        return null;
    }
}
