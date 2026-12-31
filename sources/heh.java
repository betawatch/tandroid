// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.List;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class heh extends bki {
    public final mqg a;

    public heh() {
        mqg mqgVar = new mqg();
        mqgVar.a = new ConcurrentHashMap(16, 0.75f, 10);
        mqgVar.b = new ReferenceQueue();
        this.a = mqgVar;
    }

    @Override // bki
    public final void a(Exception exc) {
        exc.printStackTrace();
        mqg mqgVar = this.a;
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) mqgVar.a;
        ReferenceQueue referenceQueue = (ReferenceQueue) mqgVar.b;
        for (Reference poll = referenceQueue.poll(); poll != null; poll = referenceQueue.poll()) {
            concurrentHashMap.remove(poll);
        }
        List<Throwable> list = (List) concurrentHashMap.get(new wdh(exc));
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
