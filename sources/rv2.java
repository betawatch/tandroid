// default package

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class rv2 implements fga {
    public final AtomicReference a;

    public rv2(lga lgaVar) {
        this.a = new AtomicReference(lgaVar);
    }

    @Override // fga
    public final Iterator iterator() {
        fga fgaVar = (fga) this.a.getAndSet(null);
        if (fgaVar != null) {
            return fgaVar.iterator();
        }
        bqb.d("This sequence can be consumed only once.");
        return null;
    }
}
