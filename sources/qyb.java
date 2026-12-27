// default package

import java.util.List;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class qyb extends ve3 implements jyb {
    public jyb a;
    public long b;

    @Override // jyb
    public final List C(long j) {
        jyb jybVar = this.a;
        jybVar.getClass();
        return jybVar.C(j - this.b);
    }

    @Override // jyb
    public final int Q() {
        jyb jybVar = this.a;
        jybVar.getClass();
        return jybVar.Q();
    }

    @Override // ve3, q31
    public final void clear() {
        super.clear();
        this.a = null;
    }

    @Override // jyb
    public final int d(long j) {
        jyb jybVar = this.a;
        jybVar.getClass();
        return jybVar.d(j - this.b);
    }

    @Override // jyb
    public final long u(int i) {
        jyb jybVar = this.a;
        jybVar.getClass();
        return jybVar.u(i) + this.b;
    }
}
