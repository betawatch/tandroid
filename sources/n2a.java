// default package

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class n2a implements g96, Serializable {
    public static final AtomicReferenceFieldUpdater c = AtomicReferenceFieldUpdater.newUpdater(n2a.class, Object.class, "b");
    public volatile vw4 a;
    public volatile Object b;

    @Override // g96
    public final Object getValue() {
        Object obj = this.b;
        ach achVar = ach.c;
        if (obj != achVar) {
            return obj;
        }
        vw4 vw4Var = this.a;
        if (vw4Var != null) {
            Object invoke = vw4Var.invoke();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = c;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, achVar, invoke)) {
                if (atomicReferenceFieldUpdater.get(this) != achVar) {
                }
            }
            this.a = null;
            return invoke;
        }
        return this.b;
    }

    public final String toString() {
        return this.b != ach.c ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
