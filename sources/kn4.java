// default package

import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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
        return this.a.equals(kn4Var.a) && gy5.a(this.b, kn4Var.b);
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
