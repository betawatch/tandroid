// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class fhd extends eff {
    public final WeakReference a;

    public fhd(ghd ghdVar) {
        this.a = new WeakReference(ghdVar);
    }

    @Override // eff
    public final void a() {
        ghd ghdVar = (ghd) this.a.get();
        if (ghdVar == null) {
            return;
        }
        ghdVar.j();
    }
}
