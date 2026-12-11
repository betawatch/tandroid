// default package

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class pv2 implements xfa {
    public final AtomicReference a;

    public pv2(dga dgaVar) {
        this.a = new AtomicReference(dgaVar);
    }

    @Override // xfa
    public final Iterator iterator() {
        xfa xfaVar = (xfa) this.a.getAndSet(null);
        if (xfaVar != null) {
            return xfaVar.iterator();
        }
        xpb.d("This sequence can be consumed only once.");
        return null;
    }
}
