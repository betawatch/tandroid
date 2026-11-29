// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class np7 implements kp7 {
    public final op7 a;
    public final WeakReference b;
    public final int c;

    public np7(op7 op7Var, kp7 kp7Var) {
        this.a = op7Var;
        this.b = new WeakReference(kp7Var);
        this.c = System.identityHashCode(kp7Var);
    }

    @Override // kp7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        kp7 kp7Var = (kp7) this.b.get();
        if (kp7Var != null) {
            kp7Var.didReceivedNotification(i, i2, objArr);
        } else {
            this.a.n(this, i);
        }
    }

    public final boolean equals(Object obj) {
        kp7 kp7Var;
        if (this != obj) {
            return (obj instanceof np7) && (kp7Var = (kp7) this.b.get()) != null && kp7Var == ((np7) obj).b.get();
        }
        return true;
    }

    public final int hashCode() {
        return this.c;
    }
}
