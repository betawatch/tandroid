// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class k99 implements df4, svc {
    public final /* synthetic */ mxa a;

    public /* synthetic */ k99(mxa mxaVar) {
        this.a = mxaVar;
    }

    @Override // df4
    public final void L(int i, float f, float f2, ef4 ef4Var) {
        this.a.o();
    }

    @Override // svc
    public final Object i(Integer num, Object obj) {
        mxa mxaVar = this.a;
        mxaVar.j();
        if (num.intValue() != -1) {
            return Boolean.FALSE;
        }
        mxaVar.i(new j99(mxaVar, (byte) 1), null);
        return Boolean.TRUE;
    }

    @Override // df4
    public final void z0(float f, int i) {
    }
}
