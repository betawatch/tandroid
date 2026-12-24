// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class t74 implements tqb, e99 {
    public final HashMap a = new HashMap();
    public ArrayDeque b = new ArrayDeque();
    public final Executor c;

    public t74(Executor executor) {
        this.c = executor;
    }

    public final void a(nm4 nm4Var) {
        Executor executor = this.c;
        synchronized (this) {
            executor.getClass();
            if (!this.a.containsKey(h93.class)) {
                this.a.put(h93.class, new ConcurrentHashMap());
            }
            ((ConcurrentHashMap) this.a.get(h93.class)).put(nm4Var, executor);
        }
    }
}
