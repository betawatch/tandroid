// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class c64 implements ihb, b39 {
    public final HashMap a = new HashMap();
    public ArrayDeque b = new ArrayDeque();
    public final Executor c;

    public c64(Executor executor) {
        this.c = executor;
    }

    public final void a(tk4 tk4Var) {
        Executor executor = this.c;
        synchronized (this) {
            executor.getClass();
            if (!this.a.containsKey(d73.class)) {
                this.a.put(d73.class, new ConcurrentHashMap());
            }
            ((ConcurrentHashMap) this.a.get(d73.class)).put(tk4Var, executor);
        }
    }
}
