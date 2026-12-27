// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class rb4 implements bxb, re9 {
    public final HashMap a = new HashMap();
    public ArrayDeque b = new ArrayDeque();
    public final Executor c;

    public rb4(Executor executor) {
        this.c = executor;
    }

    public final void a(zq4 zq4Var) {
        Executor executor = this.c;
        synchronized (this) {
            executor.getClass();
            if (!this.a.containsKey(nb3.class)) {
                this.a.put(nb3.class, new ConcurrentHashMap());
            }
            ((ConcurrentHashMap) this.a.get(nb3.class)).put(zq4Var, executor);
        }
    }
}
