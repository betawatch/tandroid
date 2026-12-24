// default package

import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class is4 {
    public final CountDownLatch a;
    public r33 b = null;

    public is4(CountDownLatch countDownLatch) {
        this.a = countDownLatch;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof is4)) {
            return false;
        }
        is4 is4Var = (is4) obj;
        return this.a.equals(is4Var.a) && q46.a(this.b, is4Var.b);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        r33 r33Var = this.b;
        return hashCode + (r33Var == null ? 0 : r33Var.hashCode());
    }

    public final String toString() {
        return "Dependency(latch=" + this.a + ", subscriber=" + this.b + ')';
    }
}
