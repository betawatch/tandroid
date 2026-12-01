// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ay8 implements z94, mhc {
    public final /* synthetic */ bla a;

    public /* synthetic */ ay8(bla blaVar) {
        this.a = blaVar;
    }

    @Override // mhc
    public final Object g(Integer num, Object obj) {
        bla blaVar = this.a;
        blaVar.i();
        if (num.intValue() != -1) {
            return Boolean.FALSE;
        }
        blaVar.h(new by8(blaVar, (byte) 1), null);
        return Boolean.TRUE;
    }

    @Override // z94
    public final void v(int i, float f, float f2, aa4 aa4Var) {
        this.a.l();
    }

    @Override // z94
    public final void D(float f, int i) {
    }
}
