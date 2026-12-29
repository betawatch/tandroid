// default package

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class lv2 implements cia {
    public final AtomicReference a;

    public lv2(lia liaVar) {
        this.a = new AtomicReference(liaVar);
    }

    @Override // cia
    public final Iterator iterator() {
        cia ciaVar = (cia) this.a.getAndSet(null);
        if (ciaVar != null) {
            return ciaVar.iterator();
        }
        rfe.b("This sequence can be consumed only once.");
        return null;
    }
}
