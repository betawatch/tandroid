// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class b64 implements ghb, r09 {
    public final HashMap a = new HashMap();
    public ArrayDeque b = new ArrayDeque();
    public final Executor c;

    public b64(Executor executor) {
        this.c = executor;
    }

    public final void a(qj4 qj4Var) {
        Executor executor = this.c;
        synchronized (this) {
            executor.getClass();
            if (!this.a.containsKey(z73.class)) {
                this.a.put(z73.class, new ConcurrentHashMap());
            }
            ((ConcurrentHashMap) this.a.get(z73.class)).put(qj4Var, executor);
        }
    }
}
