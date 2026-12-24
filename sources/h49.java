// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h49 implements nb4, wpc {
    public final /* synthetic */ mra a;

    public /* synthetic */ h49(mra mraVar) {
        this.a = mraVar;
    }

    @Override // wpc
    public final Object i(Integer num, Object obj) {
        mra mraVar = this.a;
        mraVar.j();
        if (num.intValue() != -1) {
            return Boolean.FALSE;
        }
        mraVar.i(new g49(mraVar, (byte) 1), null);
        return Boolean.TRUE;
    }

    @Override // nb4
    public final void y(int i, float f, float f2, ob4 ob4Var) {
        this.a.o();
    }

    @Override // nb4
    public final void o0(float f, int i) {
    }
}
