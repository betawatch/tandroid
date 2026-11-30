// default package

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class av9 implements j36, Serializable {
    public static final AtomicReferenceFieldUpdater c = AtomicReferenceFieldUpdater.newUpdater(av9.class, Object.class, "b");
    public volatile ps4 a;
    public volatile Object b;

    @Override // j36
    public final Object getValue() {
        Object obj = this.b;
        og5 og5Var = og5.d;
        if (obj != og5Var) {
            return obj;
        }
        ps4 ps4Var = this.a;
        if (ps4Var != null) {
            Object invoke = ps4Var.invoke();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = c;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, og5Var, invoke)) {
                if (atomicReferenceFieldUpdater.get(this) != og5Var) {
                }
            }
            this.a = null;
            return invoke;
        }
        return this.b;
    }

    public final String toString() {
        return this.b != og5.d ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
