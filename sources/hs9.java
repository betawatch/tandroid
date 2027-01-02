// default package

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class hs9 implements q36, Serializable {
    public static final AtomicReferenceFieldUpdater c = AtomicReferenceFieldUpdater.newUpdater(hs9.class, Object.class, "b");
    public volatile ls4 a;
    public volatile Object b;

    @Override // q36
    public final Object getValue() {
        Object obj = this.b;
        hjh hjhVar = hjh.d;
        if (obj != hjhVar) {
            return obj;
        }
        ls4 ls4Var = this.a;
        if (ls4Var != null) {
            Object invoke = ls4Var.invoke();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = c;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, hjhVar, invoke)) {
                if (atomicReferenceFieldUpdater.get(this) != hjhVar) {
                }
            }
            this.a = null;
            return invoke;
        }
        return this.b;
    }

    public final String toString() {
        return this.b != hjh.d ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
