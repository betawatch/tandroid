// default package

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class p1a implements x86, Serializable {
    public static final AtomicReferenceFieldUpdater c = AtomicReferenceFieldUpdater.newUpdater(p1a.class, Object.class, "b");
    public volatile rv4 a;
    public volatile Object b;

    @Override // x86
    public final Object getValue() {
        Object obj = this.b;
        am5 am5Var = am5.d;
        if (obj != am5Var) {
            return obj;
        }
        rv4 rv4Var = this.a;
        if (rv4Var != null) {
            Object invoke = rv4Var.invoke();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = c;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, am5Var, invoke)) {
                if (atomicReferenceFieldUpdater.get(this) != am5Var) {
                }
            }
            this.a = null;
            return invoke;
        }
        return this.b;
    }

    public final String toString() {
        return this.b != am5.d ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
