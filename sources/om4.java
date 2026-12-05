// default package

import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class om4 {
    public final CountDownLatch a;
    public q03 b = null;

    public om4(CountDownLatch countDownLatch) {
        this.a = countDownLatch;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof om4)) {
            return false;
        }
        om4 om4Var = (om4) obj;
        return this.a.equals(om4Var.a) && yv5.a(this.b, om4Var.b);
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
