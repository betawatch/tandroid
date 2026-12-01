// default package

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class ou2 implements cda {
    public final AtomicReference a;

    public ou2(ida idaVar) {
        this.a = new AtomicReference(idaVar);
    }

    @Override // cda
    public final Iterator iterator() {
        cda cdaVar = (cda) this.a.getAndSet(null);
        if (cdaVar != null) {
            return cdaVar.iterator();
        }
        qmb.g("This sequence can be consumed only once.");
        return null;
    }
}
