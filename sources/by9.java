// default package

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class by9 implements e66, Serializable {
    public static final AtomicReferenceFieldUpdater c = AtomicReferenceFieldUpdater.newUpdater(by9.class, Object.class, "b");
    public volatile ku4 a;
    public volatile Object b;

    @Override // e66
    public final Object getValue() {
        Object obj = this.b;
        kj5 kj5Var = kj5.d;
        if (obj != kj5Var) {
            return obj;
        }
        ku4 ku4Var = this.a;
        if (ku4Var != null) {
            Object invoke = ku4Var.invoke();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = c;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, kj5Var, invoke)) {
                if (atomicReferenceFieldUpdater.get(this) != kj5Var) {
                }
            }
            this.a = null;
            return invoke;
        }
        return this.b;
    }

    public final String toString() {
        return this.b != kj5.d ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
