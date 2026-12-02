// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class nr7 implements kr7 {
    public final or7 a;
    public final WeakReference b;
    public final int c;

    public nr7(or7 or7Var, kr7 kr7Var) {
        this.a = or7Var;
        this.b = new WeakReference(kr7Var);
        this.c = System.identityHashCode(kr7Var);
    }

    @Override // kr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        kr7 kr7Var = (kr7) this.b.get();
        if (kr7Var != null) {
            kr7Var.didReceivedNotification(i, i2, objArr);
        } else {
            this.a.n(this, i);
        }
    }

    public final boolean equals(Object obj) {
        kr7 kr7Var;
        if (this != obj) {
            return (obj instanceof nr7) && (kr7Var = (kr7) this.b.get()) != null && kr7Var == ((nr7) obj).b.get();
        }
        return true;
    }

    public final int hashCode() {
        return this.c;
    }
}
