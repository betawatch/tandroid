// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class t74 implements aob, e79 {
    public final HashMap a = new HashMap();
    public ArrayDeque b = new ArrayDeque();
    public final Executor c;

    public t74(Executor executor) {
        this.c = executor;
    }

    public final void a(im4 im4Var) {
        Executor executor = this.c;
        synchronized (this) {
            executor.getClass();
            if (!this.a.containsKey(m93.class)) {
                this.a.put(m93.class, new ConcurrentHashMap());
            }
            ((ConcurrentHashMap) this.a.get(m93.class)).put(im4Var, executor);
        }
    }
}
