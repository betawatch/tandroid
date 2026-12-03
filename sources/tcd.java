// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
