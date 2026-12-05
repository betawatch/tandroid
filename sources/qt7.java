// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class qt7 implements nt7 {
    public final rt7 a;
    public final WeakReference b;
    public final int c;

    public qt7(rt7 rt7Var, nt7 nt7Var) {
        this.a = rt7Var;
        this.b = new WeakReference(nt7Var);
        this.c = System.identityHashCode(nt7Var);
    }

    @Override // nt7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        nt7 nt7Var = (nt7) this.b.get();
        if (nt7Var != null) {
            nt7Var.didReceivedNotification(i, i2, objArr);
        } else {
            this.a.n(this, i);
        }
    }

    public final boolean equals(Object obj) {
        nt7 nt7Var;
        if (this != obj) {
            return (obj instanceof qt7) && (nt7Var = (nt7) this.b.get()) != null && nt7Var == ((qt7) obj).b.get();
        }
        return true;
    }

    public final int hashCode() {
        return this.c;
    }
}
