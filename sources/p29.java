// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p29 implements pb4, rmc {
    public final /* synthetic */ lpa a;

    public /* synthetic */ p29(lpa lpaVar) {
        this.a = lpaVar;
    }

    @Override // rmc
    public final Object f(Integer num, Object obj) {
        lpa lpaVar = this.a;
        lpaVar.j();
        if (num.intValue() != -1) {
            return Boolean.FALSE;
        }
        lpaVar.i(new o29(lpaVar, (byte) 1), null);
        return Boolean.TRUE;
    }

    @Override // pb4
    public final void u(int i, float f, float f2, qb4 qb4Var) {
        this.a.o();
    }

    @Override // pb4
    public final void E(float f, int i) {
    }
}
