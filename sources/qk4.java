// default package

import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class qk4 {
    public final CountDownLatch a;
    public zz2 b = null;

    public qk4(CountDownLatch countDownLatch) {
        this.a = countDownLatch;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qk4)) {
            return false;
        }
        qk4 qk4Var = (qk4) obj;
        return this.a.equals(qk4Var.a) && pt5.a(this.b, qk4Var.b);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        zz2 zz2Var = this.b;
        return hashCode + (zz2Var == null ? 0 : zz2Var.hashCode());
    }

    public final String toString() {
        return "Dependency(latch=" + this.a + ", subscriber=" + this.b + ')';
    }
}
