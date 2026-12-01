// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
