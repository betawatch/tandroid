// default package

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class by9 implements f66, Serializable {
    public static final AtomicReferenceFieldUpdater c = AtomicReferenceFieldUpdater.newUpdater(by9.class, Object.class, "b");
    public volatile lu4 a;
    public volatile Object b;

    @Override // f66
    public final Object getValue() {
        Object obj = this.b;
        lj5 lj5Var = lj5.d;
        if (obj != lj5Var) {
            return obj;
        }
        lu4 lu4Var = this.a;
        if (lu4Var != null) {
            Object invoke = lu4Var.invoke();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = c;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, lj5Var, invoke)) {
                if (atomicReferenceFieldUpdater.get(this) != lj5Var) {
                }
            }
            this.a = null;
            return invoke;
        }
        return this.b;
    }

    public final String toString() {
        return this.b != lj5.d ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
