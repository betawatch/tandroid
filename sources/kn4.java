// default package

import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class kn4 {
    public final CountDownLatch a;
    public k13 b = null;

    public kn4(CountDownLatch countDownLatch) {
        this.a = countDownLatch;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kn4)) {
            return false;
        }
        kn4 kn4Var = (kn4) obj;
        return this.a.equals(kn4Var.a) && ey5.a(this.b, kn4Var.b);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        k13 k13Var = this.b;
        return hashCode + (k13Var == null ? 0 : k13Var.hashCode());
    }

    public final String toString() {
        return "Dependency(latch=" + this.a + ", subscriber=" + this.b + ')';
    }
}
