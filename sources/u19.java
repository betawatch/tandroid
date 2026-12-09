// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u19 implements ab4, alc {
    public final /* synthetic */ goa a;

    public /* synthetic */ u19(goa goaVar) {
        this.a = goaVar;
    }

    @Override // alc
    public final Object g(Integer num, Object obj) {
        goa goaVar = this.a;
        goaVar.j();
        if (num.intValue() != -1) {
            return Boolean.FALSE;
        }
        goaVar.i(new t19(goaVar, (byte) 1), null);
        return Boolean.TRUE;
    }

    @Override // ab4
    public final void t(int i, float f, float f2, bb4 bb4Var) {
        this.a.o();
    }

    @Override // ab4
    public final void D(float f, int i) {
    }
}
