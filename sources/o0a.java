// default package

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class o0a implements a86, Serializable {
    public static final AtomicReferenceFieldUpdater c = AtomicReferenceFieldUpdater.newUpdater(o0a.class, Object.class, "b");
    public volatile dv4 a;
    public volatile Object b;

    @Override // a86
    public final Object getValue() {
        Object obj = this.b;
        dl5 dl5Var = dl5.d;
        if (obj != dl5Var) {
            return obj;
        }
        dv4 dv4Var = this.a;
        if (dv4Var != null) {
            Object invoke = dv4Var.invoke();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = c;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, dl5Var, invoke)) {
                if (atomicReferenceFieldUpdater.get(this) != dl5Var) {
                }
            }
            this.a = null;
            return invoke;
        }
        return this.b;
    }

    public final String toString() {
        return this.b != dl5.d ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
