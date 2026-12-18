// default package

import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class pz1 implements ViewTreeObserver.OnDrawListener {
    public final /* synthetic */ k3b a;
    public final /* synthetic */ woa b;

    public pz1(k3b k3bVar, woa woaVar) {
        this.a = k3bVar;
        this.b = woaVar;
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        k3b k3bVar = this.a;
        k3bVar.post(new hq1(this, k3bVar, this.b, (byte) 7));
    }
}
