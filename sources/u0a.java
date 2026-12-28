// default package

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class u0a implements c96, Serializable {
    public static final AtomicReferenceFieldUpdater c = AtomicReferenceFieldUpdater.newUpdater(u0a.class, Object.class, "b");
    public volatile uw4 a;
    public volatile Object b;

    @Override // c96
    public final Object getValue() {
        Object obj = this.b;
        g8h g8hVar = g8h.c;
        if (obj != g8hVar) {
            return obj;
        }
        uw4 uw4Var = this.a;
        if (uw4Var != null) {
            Object invoke = uw4Var.invoke();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = c;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, g8hVar, invoke)) {
                if (atomicReferenceFieldUpdater.get(this) != g8hVar) {
                }
            }
            this.a = null;
            return invoke;
        }
        return this.b;
    }

    public final String toString() {
        return this.b != g8h.c ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
