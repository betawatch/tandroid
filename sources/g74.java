// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class g74 implements tmb, n69 {
    public final HashMap a = new HashMap();
    public ArrayDeque b = new ArrayDeque();
    public final Executor c;

    public g74(Executor executor) {
        this.c = executor;
    }

    public final void a(ul4 ul4Var) {
        Executor executor = this.c;
        synchronized (this) {
            executor.getClass();
            if (!this.a.containsKey(a93.class)) {
                this.a.put(a93.class, new ConcurrentHashMap());
            }
            ((ConcurrentHashMap) this.a.get(a93.class)).put(ul4Var, executor);
        }
    }
}
