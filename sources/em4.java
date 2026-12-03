// default package

import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class em4 {
    public final CountDownLatch a;
    public q03 b = null;

    public em4(CountDownLatch countDownLatch) {
        this.a = countDownLatch;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof em4)) {
            return false;
        }
        em4 em4Var = (em4) obj;
        return this.a.equals(em4Var.a) && ov5.a(this.b, em4Var.b);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        q03 q03Var = this.b;
        return hashCode + (q03Var == null ? 0 : q03Var.hashCode());
    }

    public final String toString() {
        return "Dependency(latch=" + this.a + ", subscriber=" + this.b + ')';
    }
}
