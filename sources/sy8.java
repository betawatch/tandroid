// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class sy8 implements ta4, kic {
    public final /* synthetic */ rla a;

    public /* synthetic */ sy8(rla rlaVar) {
        this.a = rlaVar;
    }

    @Override // ta4
    public final void D(int i, float f, float f2, ua4 ua4Var) {
        this.a.l();
    }

    @Override // kic
    public final Object g(Integer num, Object obj) {
        rla rlaVar = this.a;
        rlaVar.i();
        if (num.intValue() != -1) {
            return Boolean.FALSE;
        }
        rlaVar.h(new ty8(rlaVar, (byte) 1), null);
        return Boolean.TRUE;
    }

    @Override // ta4
    public final void G(float f, int i) {
    }
}
