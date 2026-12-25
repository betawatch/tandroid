// default package

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class iy2 implements tpa {
    public final AtomicReference a;

    public iy2(cqa cqaVar) {
        this.a = new AtomicReference(cqaVar);
    }

    @Override // tpa
    public final Iterator iterator() {
        tpa tpaVar = (tpa) this.a.getAndSet(null);
        if (tpaVar != null) {
            return tpaVar.iterator();
        }
        qac.g("This sequence can be consumed only once.");
        return null;
    }
}
