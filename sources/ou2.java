// default package

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class ou2 implements dda {
    public final AtomicReference a;

    public ou2(jda jdaVar) {
        this.a = new AtomicReference(jdaVar);
    }

    @Override // dda
    public final Iterator iterator() {
        dda ddaVar = (dda) this.a.getAndSet(null);
        if (ddaVar != null) {
            return ddaVar.iterator();
        }
        rmb.g("This sequence can be consumed only once.");
        return null;
    }
}
