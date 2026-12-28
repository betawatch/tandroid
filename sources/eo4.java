// default package

import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class eo4 {
    public final CountDownLatch a;
    public o03 b = null;

    public eo4(CountDownLatch countDownLatch) {
        this.a = countDownLatch;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof eo4)) {
            return false;
        }
        eo4 eo4Var = (eo4) obj;
        return this.a.equals(eo4Var.a) && uy5.a(this.b, eo4Var.b);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        o03 o03Var = this.b;
        return hashCode + (o03Var == null ? 0 : o03Var.hashCode());
    }

    public final String toString() {
        return "Dependency(latch=" + this.a + ", subscriber=" + this.b + ')';
    }
}
