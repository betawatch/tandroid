// default package

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class iw9 implements m46, Serializable {
    public static final AtomicReferenceFieldUpdater c = AtomicReferenceFieldUpdater.newUpdater(iw9.class, Object.class, "b");
    public volatile us4 a;
    public volatile Object b;

    @Override // m46
    public final Object getValue() {
        Object obj = this.b;
        sh5 sh5Var = sh5.d;
        if (obj != sh5Var) {
            return obj;
        }
        us4 us4Var = this.a;
        if (us4Var != null) {
            Object invoke = us4Var.invoke();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = c;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, sh5Var, invoke)) {
                if (atomicReferenceFieldUpdater.get(this) != sh5Var) {
                }
            }
            this.a = null;
            return invoke;
        }
        return this.b;
    }

    public final String toString() {
        return this.b != sh5.d ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
