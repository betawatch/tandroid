// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class dx7 implements ax7 {
    public final ex7 a;
    public final WeakReference b;
    public final int c;

    public dx7(ex7 ex7Var, ax7 ax7Var) {
        this.a = ex7Var;
        this.b = new WeakReference(ax7Var);
        this.c = System.identityHashCode(ax7Var);
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ax7 ax7Var = (ax7) this.b.get();
        if (ax7Var != null) {
            ax7Var.didReceivedNotification(i, i2, objArr);
        } else {
            this.a.n(this, i);
        }
    }

    public final boolean equals(Object obj) {
        ax7 ax7Var;
        if (this != obj) {
            return (obj instanceof dx7) && (ax7Var = (ax7) this.b.get()) != null && ax7Var == ((dx7) obj).b.get();
        }
        return true;
    }

    public final int hashCode() {
        return this.c;
    }
}
