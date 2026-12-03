// default package

import java.util.List;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
