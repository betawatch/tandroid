// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class f74 implements omb, d69 {
    public final HashMap a = new HashMap();
    public ArrayDeque b = new ArrayDeque();
    public final Executor c;

    public f74(Executor executor) {
        this.c = executor;
    }

    public final void a(ul4 ul4Var) {
        Executor executor = this.c;
        synchronized (this) {
            executor.getClass();
            if (!this.a.containsKey(y83.class)) {
                this.a.put(y83.class, new ConcurrentHashMap());
            }
            ((ConcurrentHashMap) this.a.get(y83.class)).put(ul4Var, executor);
        }
    }
}
