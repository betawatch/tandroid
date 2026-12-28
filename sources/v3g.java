// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class v3g extends c3i {
    public final WeakReference a;

    public v3g(w3g w3gVar) {
        this.a = new WeakReference(w3gVar);
    }

    @Override // c3i
    public final void a() {
        w3g w3gVar = (w3g) this.a.get();
        if (w3gVar == null) {
            return;
        }
        w3gVar.g();
    }
}
