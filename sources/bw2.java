// default package

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class bw2 implements iha {
    public final AtomicReference a;

    public bw2(oha ohaVar) {
        this.a = new AtomicReference(ohaVar);
    }

    @Override // iha
    public final Iterator iterator() {
        iha ihaVar = (iha) this.a.getAndSet(null);
        if (ihaVar != null) {
            return ihaVar.iterator();
        }
        vrb.b("This sequence can be consumed only once.");
        return null;
    }
}
