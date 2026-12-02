// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.List;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class ece extends hdf {
    public final jpb a = new jpb((byte) 14);

    @Override // hdf
    public final void a(Exception exc) {
        exc.printStackTrace();
        jpb jpbVar = this.a;
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) jpbVar.b;
        ReferenceQueue referenceQueue = (ReferenceQueue) jpbVar.c;
        for (Reference poll = referenceQueue.poll(); poll != null; poll = referenceQueue.poll()) {
            concurrentHashMap.remove(poll);
        }
        List<Throwable> list = (List) concurrentHashMap.get(new tbe(exc));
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
