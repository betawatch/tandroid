// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.List;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class cbg extends hdh {
    public final y4b a = new y4b((byte) 18);

    @Override // hdh
    public final void a(Exception exc) {
        exc.printStackTrace();
        y4b y4bVar = this.a;
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) y4bVar.b;
        ReferenceQueue referenceQueue = (ReferenceQueue) y4bVar.c;
        for (Reference poll = referenceQueue.poll(); poll != null; poll = referenceQueue.poll()) {
            concurrentHashMap.remove(poll);
        }
        List<Throwable> list = (List) concurrentHashMap.get(new rag(exc));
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
