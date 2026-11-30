// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class i54 implements dib, s19 {
    public final HashMap a = new HashMap();
    public ArrayDeque b = new ArrayDeque();
    public final Executor c;

    public i54(Executor executor) {
        this.c = executor;
    }

    public final void a(oj4 oj4Var) {
        Executor executor = this.c;
        synchronized (this) {
            executor.getClass();
            if (!this.a.containsKey(d73.class)) {
                this.a.put(d73.class, new ConcurrentHashMap());
            }
            ((ConcurrentHashMap) this.a.get(d73.class)).put(oj4Var, executor);
        }
    }
}
