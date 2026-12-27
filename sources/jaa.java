// default package

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class jaa implements ef6, Serializable {
    public static final AtomicReferenceFieldUpdater c = AtomicReferenceFieldUpdater.newUpdater(jaa.class, Object.class, "b");
    public volatile u05 a;
    public volatile Object b;

    @Override // ef6
    public final Object getValue() {
        Object obj = this.b;
        yhg yhgVar = yhg.c;
        if (obj != yhgVar) {
            return obj;
        }
        u05 u05Var = this.a;
        if (u05Var != null) {
            Object invoke = u05Var.invoke();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = c;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, yhgVar, invoke)) {
                if (atomicReferenceFieldUpdater.get(this) != yhgVar) {
                }
            }
            this.a = null;
            return invoke;
        }
        return this.b;
    }

    public final String toString() {
        return this.b != yhg.c ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
