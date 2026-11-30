// default package

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class ut2 implements saa {
    public final AtomicReference a;

    public ut2(yaa yaaVar) {
        this.a = new AtomicReference(yaaVar);
    }

    @Override // saa
    public final Iterator iterator() {
        saa saaVar = (saa) this.a.getAndSet(null);
        if (saaVar != null) {
            return saaVar.iterator();
        }
        wtb.i("This sequence can be consumed only once.");
        return null;
    }
}
