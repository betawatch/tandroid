// default package

import java.util.List;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public abstract class lkb extends ub3 implements ekb {
    public ekb a;
    public long b;

    @Override // ekb
    public final int a(long j) {
        ekb ekbVar = this.a;
        ekbVar.getClass();
        return ekbVar.a(j - this.b);
    }

    @Override // ub3, v11
    public final void clear() {
        super.clear();
        this.a = null;
    }

    @Override // ekb
    public final long d(int i) {
        ekb ekbVar = this.a;
        ekbVar.getClass();
        return ekbVar.d(i) + this.b;
    }

    @Override // ekb
    public final List f(long j) {
        ekb ekbVar = this.a;
        ekbVar.getClass();
        return ekbVar.f(j - this.b);
    }

    @Override // ekb
    public final int g() {
        ekb ekbVar = this.a;
        ekbVar.getClass();
        return ekbVar.g();
    }
}
