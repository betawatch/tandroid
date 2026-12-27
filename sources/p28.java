// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class p28 implements m28 {
    public final q28 a;
    public final WeakReference b;
    public final int c;

    public p28(q28 q28Var, m28 m28Var) {
        this.a = q28Var;
        this.b = new WeakReference(m28Var);
        this.c = System.identityHashCode(m28Var);
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        m28 m28Var = (m28) this.b.get();
        if (m28Var != null) {
            m28Var.didReceivedNotification(i, i2, objArr);
        } else {
            this.a.n(this, i);
        }
    }

    public final boolean equals(Object obj) {
        m28 m28Var;
        if (this != obj) {
            return (obj instanceof p28) && (m28Var = (m28) this.b.get()) != null && m28Var == ((p28) obj).b.get();
        }
        return true;
    }

    public final int hashCode() {
        return this.c;
    }
}
