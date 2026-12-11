// default package

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class f0a implements y76, Serializable {
    public static final AtomicReferenceFieldUpdater c = AtomicReferenceFieldUpdater.newUpdater(f0a.class, Object.class, "b");
    public volatile bv4 a;
    public volatile Object b;

    @Override // y76
    public final Object getValue() {
        Object obj = this.b;
        cl5 cl5Var = cl5.d;
        if (obj != cl5Var) {
            return obj;
        }
        bv4 bv4Var = this.a;
        if (bv4Var != null) {
            Object invoke = bv4Var.invoke();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = c;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, cl5Var, invoke)) {
                if (atomicReferenceFieldUpdater.get(this) != cl5Var) {
                }
            }
            this.a = null;
            return invoke;
        }
        return this.b;
    }

    public final String toString() {
        return this.b != cl5.d ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
