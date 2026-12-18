// default package

import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class cr4 {
    public final CountDownLatch a;
    public p23 b = null;

    public cr4(CountDownLatch countDownLatch) {
        this.a = countDownLatch;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cr4)) {
            return false;
        }
        cr4 cr4Var = (cr4) obj;
        return this.a.equals(cr4Var.a) && j36.a(this.b, cr4Var.b);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        p23 p23Var = this.b;
        return hashCode + (p23Var == null ? 0 : p23Var.hashCode());
    }

    public final String toString() {
        return "Dependency(latch=" + this.a + ", subscriber=" + this.b + ')';
    }
}
