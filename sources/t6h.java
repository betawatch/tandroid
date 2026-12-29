// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.List;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class t6h extends y9i {
    public final ul9 a = new ul9((byte) 24);

    @Override // y9i
    public final void a(Exception exc) {
        exc.printStackTrace();
        ul9 ul9Var = this.a;
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) ul9Var.b;
        ReferenceQueue referenceQueue = (ReferenceQueue) ul9Var.c;
        for (Reference poll = referenceQueue.poll(); poll != null; poll = referenceQueue.poll()) {
            concurrentHashMap.remove(poll);
        }
        List<Throwable> list = (List) concurrentHashMap.get(new i6h(exc));
        if (list == null) {
            return;
        }
        synchronized (list) {
            for (Throwable th : list) {
                System.err.print("Suppressed: ");
                th.printStackTrace();
            }
        }
    }
}
