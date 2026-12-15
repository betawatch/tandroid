// default package

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class o1a implements w86, Serializable {
    public static final AtomicReferenceFieldUpdater c = AtomicReferenceFieldUpdater.newUpdater(o1a.class, Object.class, "b");
    public volatile qv4 a;
    public volatile Object b;

    @Override // w86
    public final Object getValue() {
        Object obj = this.b;
        zl5 zl5Var = zl5.d;
        if (obj != zl5Var) {
            return obj;
        }
        qv4 qv4Var = this.a;
        if (qv4Var != null) {
            Object invoke = qv4Var.invoke();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = c;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, zl5Var, invoke)) {
                if (atomicReferenceFieldUpdater.get(this) != zl5Var) {
                }
            }
            this.a = null;
            return invoke;
        }
        return this.b;
    }

    public final String toString() {
        return this.b != zl5.d ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
