// default package

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class ay9 implements d66, Serializable {
    public static final AtomicReferenceFieldUpdater c = AtomicReferenceFieldUpdater.newUpdater(ay9.class, Object.class, "b");
    public volatile ju4 a;
    public volatile Object b;

    @Override // d66
    public final Object getValue() {
        Object obj = this.b;
        jj5 jj5Var = jj5.d;
        if (obj != jj5Var) {
            return obj;
        }
        ju4 ju4Var = this.a;
        if (ju4Var != null) {
            Object invoke = ju4Var.invoke();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = c;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, jj5Var, invoke)) {
                if (atomicReferenceFieldUpdater.get(this) != jj5Var) {
                }
            }
            this.a = null;
            return invoke;
        }
        return this.b;
    }

    public final String toString() {
        return this.b != jj5.d ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
