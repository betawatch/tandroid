// default package

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class k3a implements l96, Serializable {
    public static final AtomicReferenceFieldUpdater c = AtomicReferenceFieldUpdater.newUpdater(k3a.class, Object.class, "b");
    public volatile yv4 a;
    public volatile Object b;

    @Override // l96
    public final Object getValue() {
        Object obj = this.b;
        nm5 nm5Var = nm5.d;
        if (obj != nm5Var) {
            return obj;
        }
        yv4 yv4Var = this.a;
        if (yv4Var != null) {
            Object invoke = yv4Var.invoke();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = c;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, nm5Var, invoke)) {
                if (atomicReferenceFieldUpdater.get(this) != nm5Var) {
                }
            }
            this.a = null;
            return invoke;
        }
        return this.b;
    }

    public final String toString() {
        return this.b != nm5.d ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
