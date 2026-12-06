// default package

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class tz9 implements t66, Serializable {
    public static final AtomicReferenceFieldUpdater c = AtomicReferenceFieldUpdater.newUpdater(tz9.class, Object.class, "b");
    public volatile yu4 a;
    public volatile Object b;

    @Override // t66
    public final Object getValue() {
        Object obj = this.b;
        zj5 zj5Var = zj5.d;
        if (obj != zj5Var) {
            return obj;
        }
        yu4 yu4Var = this.a;
        if (yu4Var != null) {
            Object invoke = yu4Var.invoke();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = c;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, zj5Var, invoke)) {
                if (atomicReferenceFieldUpdater.get(this) != zj5Var) {
                }
            }
            this.a = null;
            return invoke;
        }
        return this.b;
    }

    public final String toString() {
        return this.b != zj5.d ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
