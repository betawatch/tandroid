// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.List;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class aeh extends jli {
    public final slg a;

    public aeh() {
        slg slgVar = new slg();
        slgVar.a = new ConcurrentHashMap(16, 0.75f, 10);
        slgVar.b = new ReferenceQueue();
        this.a = slgVar;
    }

    @Override // jli
    public final void a(Exception exc) {
        exc.printStackTrace();
        slg slgVar = this.a;
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) slgVar.a;
        ReferenceQueue referenceQueue = (ReferenceQueue) slgVar.b;
        for (Reference poll = referenceQueue.poll(); poll != null; poll = referenceQueue.poll()) {
            concurrentHashMap.remove(poll);
        }
        List<Throwable> list = (List) concurrentHashMap.get(new pdh(exc));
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
