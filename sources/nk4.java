// default package

import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class nk4 {
    public final CountDownLatch a;
    public ez2 b = null;

    public nk4(CountDownLatch countDownLatch) {
        this.a = countDownLatch;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nk4)) {
            return false;
        }
        nk4 nk4Var = (nk4) obj;
        return this.a.equals(nk4Var.a) && xt5.a(this.b, nk4Var.b);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        ez2 ez2Var = this.b;
        return hashCode + (ez2Var == null ? 0 : ez2Var.hashCode());
    }

    public final String toString() {
        return "Dependency(latch=" + this.a + ", subscriber=" + this.b + ')';
    }
}
