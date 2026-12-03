// default package

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class by9 implements e66, Serializable {
    public static final AtomicReferenceFieldUpdater c = AtomicReferenceFieldUpdater.newUpdater(by9.class, Object.class, "b");
    public volatile ku4 a;
    public volatile Object b;

    @Override // e66
    public final Object getValue() {
        Object obj = this.b;
        kj5 kj5Var = kj5.d;
        if (obj != kj5Var) {
            return obj;
        }
        ku4 ku4Var = this.a;
        if (ku4Var != null) {
            Object invoke = ku4Var.invoke();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = c;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, kj5Var, invoke)) {
                if (atomicReferenceFieldUpdater.get(this) != kj5Var) {
                }
            }
            this.a = null;
            return invoke;
        }
        return this.b;
    }

    public final String toString() {
        return this.b != kj5.d ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
