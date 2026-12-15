// default package

import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class hn4 {
    public final CountDownLatch a;
    public k13 b = null;

    public hn4(CountDownLatch countDownLatch) {
        this.a = countDownLatch;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hn4)) {
            return false;
        }
        hn4 hn4Var = (hn4) obj;
        return this.a.equals(hn4Var.a) && by5.a(this.b, hn4Var.b);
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
