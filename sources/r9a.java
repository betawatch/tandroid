// default package

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class r9a implements jf6, Serializable {
    public static final AtomicReferenceFieldUpdater c = AtomicReferenceFieldUpdater.newUpdater(r9a.class, Object.class, "b");
    public volatile y05 a;
    public volatile Object b;

    @Override // jf6
    public final Object getValue() {
        Object obj = this.b;
        jxe jxeVar = jxe.c;
        if (obj != jxeVar) {
            return obj;
        }
        y05 y05Var = this.a;
        if (y05Var != null) {
            Object invoke = y05Var.invoke();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = c;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, jxeVar, invoke)) {
                if (atomicReferenceFieldUpdater.get(this) != jxeVar) {
                }
            }
            this.a = null;
            return invoke;
        }
        return this.b;
    }

    public final String toString() {
        return this.b != jxe.c ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
