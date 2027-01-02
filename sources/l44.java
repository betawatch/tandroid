// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class l44 implements acb, sz8 {
    public final HashMap a = new HashMap();
    public ArrayDeque b = new ArrayDeque();
    public final Executor c;

    public l44(Executor executor) {
        this.c = executor;
    }

    public final void a(zi4 zi4Var) {
        Executor executor = this.c;
        synchronized (this) {
            executor.getClass();
            if (!this.a.containsKey(z53.class)) {
                this.a.put(z53.class, new ConcurrentHashMap());
            }
            ((ConcurrentHashMap) this.a.get(z53.class)).put(zi4Var, executor);
        }
    }
}
