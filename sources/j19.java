// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class j19 implements za4, rkc {
    public final /* synthetic */ aoa a;

    public /* synthetic */ j19(aoa aoaVar) {
        this.a = aoaVar;
    }

    @Override // rkc
    public final Object g(Integer num, Object obj) {
        aoa aoaVar = this.a;
        aoaVar.j();
        if (num.intValue() != -1) {
            return Boolean.FALSE;
        }
        aoaVar.i(new i19(aoaVar, (byte) 1), null);
        return Boolean.TRUE;
    }

    @Override // za4
    public final void q(int i, float f, float f2, ab4 ab4Var) {
        this.a.o();
    }

    @Override // za4
    public final void I(float f, int i) {
    }
}
