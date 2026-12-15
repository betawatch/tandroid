// default package

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class bw2 implements fha {
    public final AtomicReference a;

    public bw2(lha lhaVar) {
        this.a = new AtomicReference(lhaVar);
    }

    @Override // fha
    public final Iterator iterator() {
        fha fhaVar = (fha) this.a.getAndSet(null);
        if (fhaVar != null) {
            return fhaVar.iterator();
        }
        prb.b("This sequence can be consumed only once.");
        return null;
    }
}
