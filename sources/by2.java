// default package

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class by2 implements mpa {
    public final AtomicReference a;

    public by2(vpa vpaVar) {
        this.a = new AtomicReference(vpaVar);
    }

    @Override // mpa
    public final Iterator iterator() {
        mpa mpaVar = (mpa) this.a.getAndSet(null);
        if (mpaVar != null) {
            return mpaVar.iterator();
        }
        ujd.b("This sequence can be consumed only once.");
        return null;
    }
}
