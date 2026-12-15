// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class nv7 implements kv7 {
    public final ov7 a;
    public final WeakReference b;
    public final int c;

    public nv7(ov7 ov7Var, kv7 kv7Var) {
        this.a = ov7Var;
        this.b = new WeakReference(kv7Var);
        this.c = System.identityHashCode(kv7Var);
    }

    @Override // kv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        kv7 kv7Var = (kv7) this.b.get();
        if (kv7Var != null) {
            kv7Var.didReceivedNotification(i, i2, objArr);
        } else {
            this.a.n(this, i);
        }
    }

    public final boolean equals(Object obj) {
        kv7 kv7Var;
        if (this != obj) {
            return (obj instanceof nv7) && (kv7Var = (kv7) this.b.get()) != null && kv7Var == ((nv7) obj).b.get();
        }
        return true;
    }

    public final int hashCode() {
        return this.c;
    }
}
