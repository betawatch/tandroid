// default package

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class lx9 implements j56, Serializable {
    public static final AtomicReferenceFieldUpdater c = AtomicReferenceFieldUpdater.newUpdater(lx9.class, Object.class, "b");
    public volatile qt4 a;
    public volatile Object b;

    @Override // j56
    public final Object getValue() {
        Object obj = this.b;
        pi5 pi5Var = pi5.d;
        if (obj != pi5Var) {
            return obj;
        }
        qt4 qt4Var = this.a;
        if (qt4Var != null) {
            Object invoke = qt4Var.invoke();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = c;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, pi5Var, invoke)) {
                if (atomicReferenceFieldUpdater.get(this) != pi5Var) {
                }
            }
            this.a = null;
            return invoke;
        }
        return this.b;
    }

    public final String toString() {
        return this.b != pi5.d ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
