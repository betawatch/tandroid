// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class pi8 extends qub {
    public static final Object j = new Object();
    public final ju6 e;
    public final boolean f;
    public final boolean g;
    public final du6 h;
    public final long i;

    public pi8(qi8 qi8Var) {
        this.e = qi8Var.u();
        this.f = qi8Var.c0();
        this.g = qi8Var.u0();
        this.h = qi8Var.P0() ? du6.f : null;
        this.i = xec.T(qi8Var.z());
    }

    @Override // qub
    public final int b(Object obj) {
        return j != obj ? -1 : 0;
    }

    @Override // qub
    public final nub f(int i, nub nubVar, boolean z) {
        da daVar = da.c;
        Object obj = j;
        nubVar.h(obj, obj, 0, this.i, 0L, false);
        return nubVar;
    }

    @Override // qub
    public final int h() {
        return 1;
    }

    @Override // qub
    public final Object l(int i) {
        return j;
    }

    @Override // qub
    public final pub m(int i, pub pubVar, long j2) {
        pubVar.b(j, this.e, null, -9223372036854775807L, -9223372036854775807L, -9223372036854775807L, this.f, this.g, this.h, 0L, this.i, 0, 0, 0L);
        pubVar.j = false;
        return pubVar;
    }

    @Override // qub
    public final int o() {
        return 1;
    }
}
