// default package

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class hx2 implements cpa {
    public final AtomicReference a;

    public hx2(lpa lpaVar) {
        this.a = new AtomicReference(lpaVar);
    }

    @Override // cpa
    public final Iterator iterator() {
        cpa cpaVar = (cpa) this.a.getAndSet(null);
        if (cpaVar != null) {
            return cpaVar.iterator();
        }
        wzb.b("This sequence can be consumed only once.");
        return null;
    }
}
