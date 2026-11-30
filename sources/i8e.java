// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.List;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class i8e extends k9f {
    public final z9b a = new z9b((byte) 17);

    @Override // k9f
    public final void a(Exception exc) {
        exc.printStackTrace();
        z9b z9bVar = this.a;
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) z9bVar.b;
        ReferenceQueue referenceQueue = (ReferenceQueue) z9bVar.c;
        for (Reference poll = referenceQueue.poll(); poll != null; poll = referenceQueue.poll()) {
            concurrentHashMap.remove(poll);
        }
        List<Throwable> list = (List) concurrentHashMap.get(new x7e(exc));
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
