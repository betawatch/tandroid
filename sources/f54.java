// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class f54 implements wgb, j09 {
    public final HashMap a = new HashMap();
    public ArrayDeque b = new ArrayDeque();
    public final Executor c;

    public f54(Executor executor) {
        this.c = executor;
    }

    public final void a(uj4 uj4Var) {
        Executor executor = this.c;
        synchronized (this) {
            executor.getClass();
            if (!this.a.containsKey(a73.class)) {
                this.a.put(a73.class, new ConcurrentHashMap());
            }
            ((ConcurrentHashMap) this.a.get(a73.class)).put(uj4Var, executor);
        }
    }
}
