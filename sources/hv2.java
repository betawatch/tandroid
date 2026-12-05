// default package

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class hv2 implements zea {
    public final AtomicReference a;

    public hv2(ffa ffaVar) {
        this.a = new AtomicReference(ffaVar);
    }

    @Override // zea
    public final Iterator iterator() {
        zea zeaVar = (zea) this.a.getAndSet(null);
        if (zeaVar != null) {
            return zeaVar.iterator();
        }
        xob.c("This sequence can be consumed only once.");
        return null;
    }
}
