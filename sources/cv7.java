// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class cv7 implements zu7 {
    public final dv7 a;
    public final WeakReference b;
    public final int c;

    public cv7(dv7 dv7Var, zu7 zu7Var) {
        this.a = dv7Var;
        this.b = new WeakReference(zu7Var);
        this.c = System.identityHashCode(zu7Var);
    }

    @Override // zu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        zu7 zu7Var = (zu7) this.b.get();
        if (zu7Var != null) {
            zu7Var.didReceivedNotification(i, i2, objArr);
        } else {
            this.a.n(this, i);
        }
    }

    public final boolean equals(Object obj) {
        zu7 zu7Var;
        if (this != obj) {
            return (obj instanceof cv7) && (zu7Var = (zu7) this.b.get()) != null && zu7Var == ((cv7) obj).b.get();
        }
        return true;
    }

    public final int hashCode() {
        return this.c;
    }
}
