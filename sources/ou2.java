// default package

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
