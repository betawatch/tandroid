// default package

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class bw2 implements cha {
    public final AtomicReference a;

    public bw2(iha ihaVar) {
        this.a = new AtomicReference(ihaVar);
    }

    @Override // cha
    public final Iterator iterator() {
        cha chaVar = (cha) this.a.getAndSet(null);
        if (chaVar != null) {
            return chaVar.iterator();
        }
        irb.b("This sequence can be consumed only once.");
        return null;
    }
}
