// default package

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class qu2 implements yaa {
    public final AtomicReference a;

    public qu2(eba ebaVar) {
        this.a = new AtomicReference(ebaVar);
    }

    @Override // yaa
    public final Iterator iterator() {
        yaa yaaVar = (yaa) this.a.getAndSet(null);
        if (yaaVar != null) {
            return yaaVar.iterator();
        }
        okb.g("This sequence can be consumed only once.");
        return null;
    }
}
