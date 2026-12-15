// default package

import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class jn4 {
    public final CountDownLatch a;
    public k13 b = null;

    public jn4(CountDownLatch countDownLatch) {
        this.a = countDownLatch;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jn4)) {
            return false;
        }
        jn4 jn4Var = (jn4) obj;
        return this.a.equals(jn4Var.a) && dy5.a(this.b, jn4Var.b);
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
