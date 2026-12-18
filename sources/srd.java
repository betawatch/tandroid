// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class srd extends iqf {
    public final WeakReference a;

    public srd(trd trdVar) {
        this.a = new WeakReference(trdVar);
    }

    @Override // iqf
    public final void a() {
        trd trdVar = (trd) this.a.get();
        if (trdVar == null) {
            return;
        }
        trdVar.i();
    }
}
