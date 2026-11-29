// default package

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class kv9 implements e46, Serializable {
    public static final AtomicReferenceFieldUpdater c = AtomicReferenceFieldUpdater.newUpdater(kv9.class, Object.class, "b");
    public volatile us4 a;
    public volatile Object b;

    @Override // e46
    public final Object getValue() {
        Object obj = this.b;
        jh5 jh5Var = jh5.d;
        if (obj != jh5Var) {
            return obj;
        }
        us4 us4Var = this.a;
        if (us4Var != null) {
            Object invoke = us4Var.invoke();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = c;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, jh5Var, invoke)) {
                if (atomicReferenceFieldUpdater.get(this) != jh5Var) {
                }
            }
            this.a = null;
            return invoke;
        }
        return this.b;
    }

    public final String toString() {
        return this.b != jh5.d ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
