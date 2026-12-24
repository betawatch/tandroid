// default package

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class ky2 implements tqa {
    public final AtomicReference a;

    public ky2(cra craVar) {
        this.a = new AtomicReference(craVar);
    }

    @Override // tqa
    public final Iterator iterator() {
        tqa tqaVar = (tqa) this.a.getAndSet(null);
        if (tqaVar != null) {
            return tqaVar.iterator();
        }
        w5c.h("This sequence can be consumed only once.");
        return null;
    }
}
