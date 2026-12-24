// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class fud extends vsf {
    public final WeakReference a;

    public fud(gud gudVar) {
        this.a = new WeakReference(gudVar);
    }

    @Override // vsf
    public final void a() {
        gud gudVar = (gud) this.a.get();
        if (gudVar == null) {
            return;
        }
        gudVar.h();
    }
}
