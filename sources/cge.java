// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.List;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class cge extends ihf {
    public final jgc a = new jgc((byte) 15);

    @Override // ihf
    public final void a(Exception exc) {
        exc.printStackTrace();
        jgc jgcVar = this.a;
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) jgcVar.b;
        ReferenceQueue referenceQueue = (ReferenceQueue) jgcVar.c;
        for (Reference poll = referenceQueue.poll(); poll != null; poll = referenceQueue.poll()) {
            concurrentHashMap.remove(poll);
        }
        List<Throwable> list = (List) concurrentHashMap.get(new rfe(exc));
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
