// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class p7g extends t6i {
    public final WeakReference a;

    public p7g(q7g q7gVar) {
        this.a = new WeakReference(q7gVar);
    }

    @Override // t6i
    public final void a() {
        q7g q7gVar = (q7g) this.a.get();
        if (q7gVar == null) {
            return;
        }
        q7gVar.g();
    }
}
