// default package

import java.util.concurrent.TimeUnit;
import java.util.function.LongSupplier;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class dv2 extends lu2 {
    public int d;
    public fs e;
    public TimeUnit f;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [cv2] */
    /* JADX WARN: Type inference failed for: r5v0, types: [dv2, lu2] */
    public final ev2 u(yu2 yu2Var) {
        if (this.e == null) {
            long j = this.d;
            r(j >= 0 && j <= Long.MAX_VALUE, Long.valueOf(j));
        }
        if (this.f == null) {
            throw new IllegalStateException("ConfigTime " + s() + " without a unit");
        }
        String s = s();
        fs fsVar = this.e;
        if (fsVar == null) {
            final long j2 = this.d;
            fsVar = new LongSupplier(j2) { // from class: cv2
                public final /* synthetic */ int a;

                {
                    this.a = (int) j2;
                }

                @Override // java.util.function.LongSupplier
                public final long getAsLong() {
                    return this.a;
                }
            };
        }
        ev2 ev2Var = new ev2(s, fsVar, this.f, this.a);
        q(yu2Var, ev2Var);
        return ev2Var;
    }

    public final void v(long j) {
        this.d = (int) j;
        this.e = null;
    }
}
