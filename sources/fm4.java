// default package

import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class fm4 {
    public final CountDownLatch a;
    public r03 b = null;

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
        return this.a.equals(fm4Var.a) && qv5.a(this.b, fm4Var.b);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        r03 r03Var = this.b;
        return hashCode + (r03Var == null ? 0 : r03Var.hashCode());
    }

    public final String toString() {
        return "Dependency(latch=" + this.a + ", subscriber=" + this.b + ')';
    }
}
