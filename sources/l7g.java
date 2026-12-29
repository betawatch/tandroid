// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class l7g extends d7g {
    public final WeakReference c;

    public l7g(n7g n7gVar) {
        super((byte) 1);
        this.c = new WeakReference(n7gVar);
    }

    @Override // d7g
    public final void U(g9g g9gVar) {
        n7g n7gVar = (n7g) this.c.get();
        if (n7gVar == null) {
            return;
        }
        j7g j7gVar = new j7g(this, n7gVar, n7gVar, g9gVar);
        o7g o7gVar = n7gVar.a.e;
        o7gVar.sendMessage(o7gVar.obtainMessage(1, j7gVar));
    }
}
