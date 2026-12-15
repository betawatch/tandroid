// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s29 implements qb4, wmc {
    public final /* synthetic */ opa a;

    public /* synthetic */ s29(opa opaVar) {
        this.a = opaVar;
    }

    @Override // wmc
    public final Object f(Integer num, Object obj) {
        opa opaVar = this.a;
        opaVar.j();
        if (num.intValue() != -1) {
            return Boolean.FALSE;
        }
        opaVar.i(new r29(opaVar, (byte) 1), null);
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
