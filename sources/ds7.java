// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class ds7 implements as7 {
    public final es7 a;
    public final WeakReference b;
    public final int c;

    public ds7(es7 es7Var, as7 as7Var) {
        this.a = es7Var;
        this.b = new WeakReference(as7Var);
        this.c = System.identityHashCode(as7Var);
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        as7 as7Var = (as7) this.b.get();
        if (as7Var != null) {
            as7Var.didReceivedNotification(i, i2, objArr);
        } else {
            this.a.n(this, i);
        }
    }

    public final boolean equals(Object obj) {
        as7 as7Var;
        if (this != obj) {
            return (obj instanceof ds7) && (as7Var = (as7) this.b.get()) != null && as7Var == ((ds7) obj).b.get();
        }
        return true;
    }

    public final int hashCode() {
        return this.c;
    }
}
