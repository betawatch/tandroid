// default package

import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class ik4 {
    public final CountDownLatch a;
    public cz2 b = null;

    public ik4(CountDownLatch countDownLatch) {
        this.a = countDownLatch;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ik4)) {
            return false;
        }
        ik4 ik4Var = (ik4) obj;
        return this.a.equals(ik4Var.a) && us5.a(this.b, ik4Var.b);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        cz2 cz2Var = this.b;
        return hashCode + (cz2Var == null ? 0 : cz2Var.hashCode());
    }

    public final String toString() {
        return "Dependency(latch=" + this.a + ", subscriber=" + this.b + ')';
    }
}
