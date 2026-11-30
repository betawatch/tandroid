// default package

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ut2 implements yba {
    public final AtomicReference a;

    public ut2(eca ecaVar) {
        this.a = new AtomicReference(ecaVar);
    }

    @Override // yba
    public final Iterator iterator() {
        yba ybaVar = (yba) this.a.getAndSet(null);
        if (ybaVar != null) {
            return ybaVar.iterator();
        }
        llb.g("This sequence can be consumed only once.");
        return null;
    }
}
