// default package

import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class sl4 {
    public final CountDownLatch a;
    public bz2 b = null;

    public sl4(CountDownLatch countDownLatch) {
        this.a = countDownLatch;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sl4)) {
            return false;
        }
        sl4 sl4Var = (sl4) obj;
        return this.a.equals(sl4Var.a) && lv5.a(this.b, sl4Var.b);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        bz2 bz2Var = this.b;
        return hashCode + (bz2Var == null ? 0 : bz2Var.hashCode());
    }

    public final String toString() {
        return "Dependency(latch=" + this.a + ", subscriber=" + this.b + ')';
    }
}
