// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class u18 implements r18 {
    public final v18 a;
    public final WeakReference b;
    public final int c;

    public u18(v18 v18Var, r18 r18Var) {
        this.a = v18Var;
        this.b = new WeakReference(r18Var);
        this.c = System.identityHashCode(r18Var);
    }

    @Override // r18
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        r18 r18Var = (r18) this.b.get();
        if (r18Var != null) {
            r18Var.didReceivedNotification(i, i2, objArr);
        } else {
            this.a.n(this, i);
        }
    }

    public final boolean equals(Object obj) {
        r18 r18Var;
        if (this != obj) {
            return (obj instanceof u18) && (r18Var = (r18) this.b.get()) != null && r18Var == ((u18) obj).b.get();
        }
        return true;
    }

    public final int hashCode() {
        return this.c;
    }
}
