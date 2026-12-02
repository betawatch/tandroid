// default package

import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class fm4 {
    public final CountDownLatch a;
    public q03 b = null;

    public fm4(CountDownLatch countDownLatch) {
        this.a = countDownLatch;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fm4)) {
            return false;
        }
        fm4 fm4Var = (fm4) obj;
        return this.a.equals(fm4Var.a) && pv5.a(this.b, fm4Var.b);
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
