// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class tcd extends kaf {
    public final WeakReference a;

    public tcd(ucd ucdVar) {
        this.a = new WeakReference(ucdVar);
    }

    @Override // kaf
    public final void a() {
        ucd ucdVar = (ucd) this.a.get();
        if (ucdVar == null) {
            return;
        }
        ucdVar.h();
    }
}
