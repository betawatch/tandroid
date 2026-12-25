// default package

import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class gs4 {
    public final CountDownLatch a;
    public p33 b = null;

    public gs4(CountDownLatch countDownLatch) {
        this.a = countDownLatch;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gs4)) {
            return false;
        }
        gs4 gs4Var = (gs4) obj;
        return this.a.equals(gs4Var.a) && n46.a(this.b, gs4Var.b);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        p33 p33Var = this.b;
        return hashCode + (p33Var == null ? 0 : p33Var.hashCode());
    }

    public final String toString() {
        return "Dependency(latch=" + this.a + ", subscriber=" + this.b + ')';
    }
}
