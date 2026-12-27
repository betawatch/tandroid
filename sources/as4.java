// default package

import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class as4 {
    public final CountDownLatch a;
    public j33 b = null;

    public as4(CountDownLatch countDownLatch) {
        this.a = countDownLatch;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof as4)) {
            return false;
        }
        as4 as4Var = (as4) obj;
        return this.a.equals(as4Var.a) && i46.a(this.b, as4Var.b);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        j33 j33Var = this.b;
        return hashCode + (j33Var == null ? 0 : j33Var.hashCode());
    }

    public final String toString() {
        return "Dependency(latch=" + this.a + ", subscriber=" + this.b + ')';
    }
}
