// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class dhd extends cff {
    public final WeakReference a;

    public dhd(ehd ehdVar) {
        this.a = new WeakReference(ehdVar);
    }

    @Override // cff
    public final void a() {
        ehd ehdVar = (ehd) this.a.get();
        if (ehdVar == null) {
            return;
        }
        ehdVar.j();
    }
}
