// default package

import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class qm4 {
    public final CountDownLatch a;
    public v03 b = null;

    public qm4(CountDownLatch countDownLatch) {
        this.a = countDownLatch;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qm4)) {
            return false;
        }
        qm4 qm4Var = (qm4) obj;
        return this.a.equals(qm4Var.a) && dw5.a(this.b, qm4Var.b);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        v03 v03Var = this.b;
        return hashCode + (v03Var == null ? 0 : v03Var.hashCode());
    }

    public final String toString() {
        return "Dependency(latch=" + this.a + ", subscriber=" + this.b + ')';
    }
}
