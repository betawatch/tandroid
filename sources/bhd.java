// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class bhd extends aff {
    public final WeakReference a;

    public bhd(chd chdVar) {
        this.a = new WeakReference(chdVar);
    }

    @Override // aff
    public final void a() {
        chd chdVar = (chd) this.a.get();
        if (chdVar == null) {
            return;
        }
        chdVar.j();
    }
}
