// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class kq7 implements hq7 {
    public final lq7 a;
    public final WeakReference b;
    public final int c;

    public kq7(lq7 lq7Var, hq7 hq7Var) {
        this.a = lq7Var;
        this.b = new WeakReference(hq7Var);
        this.c = System.identityHashCode(hq7Var);
    }

    @Override // hq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        hq7 hq7Var = (hq7) this.b.get();
        if (hq7Var != null) {
            hq7Var.didReceivedNotification(i, i2, objArr);
        } else {
            this.a.n(this, i);
        }
    }

    public final boolean equals(Object obj) {
        hq7 hq7Var;
        if (this != obj) {
            return (obj instanceof kq7) && (hq7Var = (hq7) this.b.get()) != null && hq7Var == ((kq7) obj).b.get();
        }
        return true;
    }

    public final int hashCode() {
        return this.c;
    }
}
