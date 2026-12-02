// default package

import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
        return this.a.equals(kl4Var.a) && uu5.a(this.b, kl4Var.b);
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
