// default package

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class hv2 implements rda {
    public final AtomicReference a;

    public hv2(xda xdaVar) {
        this.a = new AtomicReference(xdaVar);
    }

    @Override // rda
    public final Iterator iterator() {
        rda rdaVar = (rda) this.a.getAndSet(null);
        if (rdaVar != null) {
            return rdaVar.iterator();
        }
        jnb.g("This sequence can be consumed only once.");
        return null;
    }
}
