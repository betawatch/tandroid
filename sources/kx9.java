// default package

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class kx9 implements k56, Serializable {
    public static final AtomicReferenceFieldUpdater c = AtomicReferenceFieldUpdater.newUpdater(kx9.class, Object.class, "b");
    public volatile rt4 a;
    public volatile Object b;

    @Override // k56
    public final Object getValue() {
        Object obj = this.b;
        qi5 qi5Var = qi5.d;
        if (obj != qi5Var) {
            return obj;
        }
        rt4 rt4Var = this.a;
        if (rt4Var != null) {
            Object invoke = rt4Var.invoke();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = c;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, qi5Var, invoke)) {
                if (atomicReferenceFieldUpdater.get(this) != qi5Var) {
                }
            }
            this.a = null;
            return invoke;
        }
        return this.b;
    }

    public final String toString() {
        return this.b != qi5.d ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
