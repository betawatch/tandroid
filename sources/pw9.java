// default package

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class pw9 implements v56, Serializable {
    public static final AtomicReferenceFieldUpdater c = AtomicReferenceFieldUpdater.newUpdater(pw9.class, Object.class, "b");
    public volatile fu4 a;
    public volatile Object b;

    @Override // v56
    public final Object getValue() {
        Object obj = this.b;
        ojh ojhVar = ojh.d;
        if (obj != ojhVar) {
            return obj;
        }
        fu4 fu4Var = this.a;
        if (fu4Var != null) {
            Object invoke = fu4Var.invoke();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = c;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, ojhVar, invoke)) {
                if (atomicReferenceFieldUpdater.get(this) != ojhVar) {
                }
            }
            this.a = null;
            return invoke;
        }
        return this.b;
    }

    public final String toString() {
        return this.b != ojh.d ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
