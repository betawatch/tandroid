// default package

import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class gn4 {
    public final CountDownLatch a;
    public h13 b = null;

    public gn4(CountDownLatch countDownLatch) {
        this.a = countDownLatch;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gn4)) {
            return false;
        }
        gn4 gn4Var = (gn4) obj;
        return this.a.equals(gn4Var.a) && ry5.a(this.b, gn4Var.b);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        h13 h13Var = this.b;
        return hashCode + (h13Var == null ? 0 : h13Var.hashCode());
    }

    public final String toString() {
        return "Dependency(latch=" + this.a + ", subscriber=" + this.b + ')';
    }
}
