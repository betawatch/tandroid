// default package

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class k9a implements cf6, Serializable {
    public static final AtomicReferenceFieldUpdater c = AtomicReferenceFieldUpdater.newUpdater(k9a.class, Object.class, "b");
    public volatile t05 a;
    public volatile Object b;

    @Override // cf6
    public final Object getValue() {
        Object obj = this.b;
        jgg jggVar = jgg.c;
        if (obj != jggVar) {
            return obj;
        }
        t05 t05Var = this.a;
        if (t05Var != null) {
            Object invoke = t05Var.invoke();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = c;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, jggVar, invoke)) {
                if (atomicReferenceFieldUpdater.get(this) != jggVar) {
                }
            }
            this.a = null;
            return invoke;
        }
        return this.b;
    }

    public final String toString() {
        return this.b != jgg.c ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
