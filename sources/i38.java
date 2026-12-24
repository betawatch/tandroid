// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class i38 implements f38 {
    public final j38 a;
    public final WeakReference b;
    public final int c;

    public i38(j38 j38Var, f38 f38Var) {
        this.a = j38Var;
        this.b = new WeakReference(f38Var);
        this.c = System.identityHashCode(f38Var);
    }

    @Override // f38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        f38 f38Var = (f38) this.b.get();
        if (f38Var != null) {
            f38Var.didReceivedNotification(i, i2, objArr);
        } else {
            this.a.n(this, i);
        }
    }

    public final boolean equals(Object obj) {
        f38 f38Var;
        if (this != obj) {
            return (obj instanceof i38) && (f38Var = (f38) this.b.get()) != null && f38Var == ((i38) obj).b.get();
        }
        return true;
    }

    public final int hashCode() {
        return this.c;
    }
}
