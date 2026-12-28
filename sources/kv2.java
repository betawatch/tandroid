// default package

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class kv2 implements iga {
    public final AtomicReference a;

    public kv2(rga rgaVar) {
        this.a = new AtomicReference(rgaVar);
    }

    @Override // iga
    public final Iterator iterator() {
        iga igaVar = (iga) this.a.getAndSet(null);
        if (igaVar != null) {
            return igaVar.iterator();
        }
        vce.b("This sequence can be consumed only once.");
        return null;
    }
}
