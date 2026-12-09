// default package

import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class um4 {
    public final CountDownLatch a;
    public a13 b = null;

    public um4(CountDownLatch countDownLatch) {
        this.a = countDownLatch;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof um4)) {
            return false;
        }
        um4 um4Var = (um4) obj;
        return this.a.equals(um4Var.a) && hx5.a(this.b, um4Var.b);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        a13 a13Var = this.b;
        return hashCode + (a13Var == null ? 0 : a13Var.hashCode());
    }

    public final String toString() {
        return "Dependency(latch=" + this.a + ", subscriber=" + this.b + ')';
    }
}
