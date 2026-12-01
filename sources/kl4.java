// default package

import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class kl4 {
    public final CountDownLatch a;
    public xz2 b = null;

    public kl4(CountDownLatch countDownLatch) {
        this.a = countDownLatch;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kl4)) {
            return false;
        }
        kl4 kl4Var = (kl4) obj;
        return this.a.equals(kl4Var.a) && vu5.a(this.b, kl4Var.b);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        xz2 xz2Var = this.b;
        return hashCode + (xz2Var == null ? 0 : xz2Var.hashCode());
    }

    public final String toString() {
        return "Dependency(latch=" + this.a + ", subscriber=" + this.b + ')';
    }
}
