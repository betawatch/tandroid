// default package

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class iz9 implements o66, Serializable {
    public static final AtomicReferenceFieldUpdater c = AtomicReferenceFieldUpdater.newUpdater(iz9.class, Object.class, "b");
    public volatile tu4 a;
    public volatile Object b;

    @Override // o66
    public final Object getValue() {
        Object obj = this.b;
        tj5 tj5Var = tj5.d;
        if (obj != tj5Var) {
            return obj;
        }
        tu4 tu4Var = this.a;
        if (tu4Var != null) {
            Object invoke = tu4Var.invoke();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = c;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, tj5Var, invoke)) {
                if (atomicReferenceFieldUpdater.get(this) != tj5Var) {
                }
            }
            this.a = null;
            return invoke;
        }
        return this.b;
    }

    public final String toString() {
        return this.b != tj5.d ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
