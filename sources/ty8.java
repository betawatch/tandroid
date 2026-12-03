// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ty8 implements ta4, kic {
    public final /* synthetic */ sla a;

    public /* synthetic */ ty8(sla slaVar) {
        this.a = slaVar;
    }

    @Override // ta4
    public final void D(int i, float f, float f2, ua4 ua4Var) {
        this.a.n();
    }

    @Override // kic
    public final Object g(Integer num, Object obj) {
        sla slaVar = this.a;
        slaVar.j();
        if (num.intValue() != -1) {
            return Boolean.FALSE;
        }
        slaVar.i(new uy8(slaVar, (byte) 1), null);
        return Boolean.TRUE;
    }

    @Override // ta4
    public final void G(float f, int i) {
    }
}
