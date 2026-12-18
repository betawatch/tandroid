// default package

import android.graphics.Color;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class qn0 extends nn0 {
    public final /* synthetic */ f6c s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qn0(f6c f6cVar, f6c f6cVar2) {
        super(f6cVar);
        this.s = f6cVar2;
    }

    @Override // nn0, kn0
    public final float C0() {
        return j6c.g1(this.s) ? cm.O(1.0f) : this.r;
    }

    @Override // nn0, zm0
    public final int C1() {
        f6c f6cVar = this.s;
        return j6c.g1(f6cVar) ? j6c.u0(j6c.ra, f6cVar) : a(this.b);
    }

    @Override // nn0, zm0
    public final int G0() {
        int a = a(this.d);
        f6c f6cVar = this.s;
        if (!j6c.g1(f6cVar) || Color.alpha(j6c.u0(j6c.qa, f6cVar)) == 0) {
            return a;
        }
        return 0;
    }

    @Override // nn0, zm0
    public final int O() {
        int a = a(this.c);
        f6c f6cVar = this.s;
        if (!j6c.g1(f6cVar) || Color.alpha(j6c.u0(j6c.qa, f6cVar)) == 0) {
            return a;
        }
        return 0;
    }

    @Override // nn0, kn0
    public final float d1() {
        return j6c.g1(this.s) ? cm.O(2.25f) : this.n;
    }

    @Override // nn0, zm0
    public final float n1() {
        return cm.O(0.6f);
    }

    @Override // nn0, zm0
    public final int o1() {
        f6c f6cVar = this.s;
        if (j6c.g1(f6cVar)) {
            return j6c.u0(j6c.sa, f6cVar);
        }
        return 0;
    }

    @Override // nn0, zm0
    public final int z0() {
        f6c f6cVar = this.s;
        if (j6c.g1(f6cVar)) {
            return j6c.u0(j6c.qa, f6cVar);
        }
        return 0;
    }
}
