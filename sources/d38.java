// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class d38 implements a38 {
    public final e38 a;
    public final WeakReference b;
    public final int c;

    public d38(e38 e38Var, a38 a38Var) {
        this.a = e38Var;
        this.b = new WeakReference(a38Var);
        this.c = System.identityHashCode(a38Var);
    }

    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        a38 a38Var = (a38) this.b.get();
        if (a38Var != null) {
            a38Var.didReceivedNotification(i, i2, objArr);
        } else {
            this.a.n(this, i);
        }
    }

    public final boolean equals(Object obj) {
        a38 a38Var;
        if (this != obj) {
            return (obj instanceof d38) && (a38Var = (a38) this.b.get()) != null && a38Var == ((d38) obj).b.get();
        }
        return true;
    }

    public final int hashCode() {
        return this.c;
    }
}
