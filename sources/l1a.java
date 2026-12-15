// default package

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class l1a implements u86, Serializable {
    public static final AtomicReferenceFieldUpdater c = AtomicReferenceFieldUpdater.newUpdater(l1a.class, Object.class, "b");
    public volatile ov4 a;
    public volatile Object b;

    @Override // u86
    public final Object getValue() {
        Object obj = this.b;
        xl5 xl5Var = xl5.d;
        if (obj != xl5Var) {
            return obj;
        }
        ov4 ov4Var = this.a;
        if (ov4Var != null) {
            Object invoke = ov4Var.invoke();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = c;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, xl5Var, invoke)) {
                if (atomicReferenceFieldUpdater.get(this) != xl5Var) {
                }
            }
            this.a = null;
            return invoke;
        }
        return this.b;
    }

    public final String toString() {
        return this.b != xl5.d ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
