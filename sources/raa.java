// default package

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class raa implements mf6, Serializable {
    public static final AtomicReferenceFieldUpdater c = AtomicReferenceFieldUpdater.newUpdater(raa.class, Object.class, "b");
    public volatile a15 a;
    public volatile Object b;

    @Override // mf6
    public final Object getValue() {
        Object obj = this.b;
        sye syeVar = sye.c;
        if (obj != syeVar) {
            return obj;
        }
        a15 a15Var = this.a;
        if (a15Var != null) {
            Object invoke = a15Var.invoke();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = c;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, syeVar, invoke)) {
                if (atomicReferenceFieldUpdater.get(this) != syeVar) {
                }
            }
            this.a = null;
            return invoke;
        }
        return this.b;
    }

    public final String toString() {
        return this.b != sye.c ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
