// default package

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
