// default package

import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class tm4 {
    public final CountDownLatch a;
    public x03 b = null;

    public tm4(CountDownLatch countDownLatch) {
        this.a = countDownLatch;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tm4)) {
            return false;
        }
        tm4 tm4Var = (tm4) obj;
        return this.a.equals(tm4Var.a) && fx5.a(this.b, tm4Var.b);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        x03 x03Var = this.b;
        return hashCode + (x03Var == null ? 0 : x03Var.hashCode());
    }

    public final String toString() {
        return "Dependency(latch=" + this.a + ", subscriber=" + this.b + ')';
    }
}
