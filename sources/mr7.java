// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class mr7 implements jr7 {
    public final nr7 a;
    public final WeakReference b;
    public final int c;

    public mr7(nr7 nr7Var, jr7 jr7Var) {
        this.a = nr7Var;
        this.b = new WeakReference(jr7Var);
        this.c = System.identityHashCode(jr7Var);
    }

    @Override // jr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        jr7 jr7Var = (jr7) this.b.get();
        if (jr7Var != null) {
            jr7Var.didReceivedNotification(i, i2, objArr);
        } else {
            this.a.n(this, i);
        }
    }

    public final boolean equals(Object obj) {
        jr7 jr7Var;
        if (this != obj) {
            return (obj instanceof mr7) && (jr7Var = (jr7) this.b.get()) != null && jr7Var == ((mr7) obj).b.get();
        }
        return true;
    }

    public final int hashCode() {
        return this.c;
    }
}
