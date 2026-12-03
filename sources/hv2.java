// default package

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
