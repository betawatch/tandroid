// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class c74 implements xlb, e59 {
    public final HashMap a = new HashMap();
    public ArrayDeque b = new ArrayDeque();
    public final Executor c;

    public c74(Executor executor) {
        this.c = executor;
    }

    public final void a(ql4 ql4Var) {
        Executor executor = this.c;
        synchronized (this) {
            executor.getClass();
            if (!this.a.containsKey(v83.class)) {
                this.a.put(v83.class, new ConcurrentHashMap());
            }
            ((ConcurrentHashMap) this.a.get(v83.class)).put(ql4Var, executor);
        }
    }
}
