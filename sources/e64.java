// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class e64 implements ijb, v29 {
    public final HashMap a = new HashMap();
    public ArrayDeque b = new ArrayDeque();
    public final Executor c;

    public e64(Executor executor) {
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
