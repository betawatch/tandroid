// default package

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class r1a implements z86, Serializable {
    public static final AtomicReferenceFieldUpdater c = AtomicReferenceFieldUpdater.newUpdater(r1a.class, Object.class, "b");
    public volatile tv4 a;
    public volatile Object b;

    @Override // z86
    public final Object getValue() {
        Object obj = this.b;
        cm5 cm5Var = cm5.d;
        if (obj != cm5Var) {
            return obj;
        }
        tv4 tv4Var = this.a;
        if (tv4Var != null) {
            Object invoke = tv4Var.invoke();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = c;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, cm5Var, invoke)) {
                if (atomicReferenceFieldUpdater.get(this) != cm5Var) {
                }
            }
            this.a = null;
            return invoke;
        }
        return this.b;
    }

    public final String toString() {
        return this.b != cm5.d ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
