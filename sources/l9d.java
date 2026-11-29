// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class l9d extends z6f {
    public final WeakReference a;

    public l9d(m9d m9dVar) {
        this.a = new WeakReference(m9dVar);
    }

    @Override // z6f
    public final void a() {
        m9d m9dVar = (m9d) this.a.get();
        if (m9dVar == null) {
            return;
        }
        m9dVar.g();
    }
}
