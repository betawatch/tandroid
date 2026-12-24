// default package

import java.util.concurrent.TimeUnit;
import java.util.function.LongSupplier;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class bv2 extends ju2 {
    public int d;
    public fs e;
    public TimeUnit f;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [av2] */
    /* JADX WARN: Type inference failed for: r5v0, types: [bv2, ju2] */
    public final cv2 u(wu2 wu2Var) {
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
            fsVar = new LongSupplier(j2) { // from class: av2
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
        cv2 cv2Var = new cv2(s, fsVar, this.f, this.a);
        q(wu2Var, cv2Var);
        return cv2Var;
    }

    public final void v(long j) {
        this.d = (int) j;
        this.e = null;
    }
}
