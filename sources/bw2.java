// default package

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class bw2 implements gha {
    public final AtomicReference a;

    public bw2(mha mhaVar) {
        this.a = new AtomicReference(mhaVar);
    }

    @Override // gha
    public final Iterator iterator() {
        gha ghaVar = (gha) this.a.getAndSet(null);
        if (ghaVar != null) {
            return ghaVar.iterator();
        }
        trb.b("This sequence can be consumed only once.");
        return null;
    }
}
