// default package

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class d9a implements de6, Serializable {
    public static final AtomicReferenceFieldUpdater c = AtomicReferenceFieldUpdater.newUpdater(d9a.class, Object.class, "b");
    public volatile vz4 a;
    public volatile Object b;

    @Override // de6
    public final Object getValue() {
        Object obj = this.b;
        ewe eweVar = ewe.c;
        if (obj != eweVar) {
            return obj;
        }
        vz4 vz4Var = this.a;
        if (vz4Var != null) {
            Object invoke = vz4Var.invoke();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = c;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, eweVar, invoke)) {
                if (atomicReferenceFieldUpdater.get(this) != eweVar) {
                }
            }
            this.a = null;
            return invoke;
        }
        return this.b;
    }

    public final String toString() {
        return this.b != ewe.c ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
