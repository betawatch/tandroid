// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class d64 implements jjb, w29 {
    public final HashMap a = new HashMap();
    public ArrayDeque b = new ArrayDeque();
    public final Executor c;

    public d64(Executor executor) {
        this.c = executor;
    }

    public final void a(kk4 kk4Var) {
        Executor executor = this.c;
        synchronized (this) {
            executor.getClass();
            if (!this.a.containsKey(x73.class)) {
                this.a.put(x73.class, new ConcurrentHashMap());
            }
            ((ConcurrentHashMap) this.a.get(x73.class)).put(kk4Var, executor);
        }
    }
}
