// default package

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class iv2 implements sda {
    public final AtomicReference a;

    public iv2(yda ydaVar) {
        this.a = new AtomicReference(ydaVar);
    }

    @Override // sda
    public final Iterator iterator() {
        sda sdaVar = (sda) this.a.getAndSet(null);
        if (sdaVar != null) {
            return sdaVar.iterator();
        }
        knb.g("This sequence can be consumed only once.");
        return null;
    }
}
