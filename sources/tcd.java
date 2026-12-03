// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
