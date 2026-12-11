// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class qu7 implements nu7 {
    public final ru7 a;
    public final WeakReference b;
    public final int c;

    public qu7(ru7 ru7Var, nu7 nu7Var) {
        this.a = ru7Var;
        this.b = new WeakReference(nu7Var);
        this.c = System.identityHashCode(nu7Var);
    }

    @Override // nu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        nu7 nu7Var = (nu7) this.b.get();
        if (nu7Var != null) {
            nu7Var.didReceivedNotification(i, i2, objArr);
        } else {
            this.a.n(this, i);
        }
    }

    public final boolean equals(Object obj) {
        nu7 nu7Var;
        if (this != obj) {
            return (obj instanceof qu7) && (nu7Var = (nu7) this.b.get()) != null && nu7Var == ((qu7) obj).b.get();
        }
        return true;
    }

    public final int hashCode() {
        return this.c;
    }
}
