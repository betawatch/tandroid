// default package

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class hv2 implements sda {
    public final AtomicReference a;

    public hv2(yda ydaVar) {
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
