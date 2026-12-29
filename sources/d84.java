// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class d84 implements tob, k89 {
    public final HashMap a = new HashMap();
    public ArrayDeque b = new ArrayDeque();
    public final Executor c;

    public d84(Executor executor) {
        this.c = executor;
    }

    public final void a(gn4 gn4Var) {
        Executor executor = this.c;
        synchronized (this) {
            executor.getClass();
            if (!this.a.containsKey(s83.class)) {
                this.a.put(s83.class, new ConcurrentHashMap());
            }
            ((ConcurrentHashMap) this.a.get(s83.class)).put(gn4Var, executor);
        }
    }
}
