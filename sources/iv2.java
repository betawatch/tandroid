// default package

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
