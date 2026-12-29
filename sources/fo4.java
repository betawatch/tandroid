// default package

import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class fo4 {
    public final CountDownLatch a;
    public q03 b = null;

    public fo4(CountDownLatch countDownLatch) {
        this.a = countDownLatch;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fo4)) {
            return false;
        }
        fo4 fo4Var = (fo4) obj;
        return this.a.equals(fo4Var.a) && vy5.a(this.b, fo4Var.b);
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
