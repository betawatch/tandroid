// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q29 implements qb4, tmc {
    public final /* synthetic */ mpa a;

    public /* synthetic */ q29(mpa mpaVar) {
        this.a = mpaVar;
    }

    @Override // tmc
    public final Object f(Integer num, Object obj) {
        mpa mpaVar = this.a;
        mpaVar.j();
        if (num.intValue() != -1) {
            return Boolean.FALSE;
        }
        mpaVar.i(new p29(mpaVar, (byte) 1), null);
        return Boolean.TRUE;
    }

    @Override // qb4
    public final void u(int i, float f, float f2, rb4 rb4Var) {
        this.a.o();
    }

    @Override // qb4
    public final void E(float f, int i) {
    }
}
