// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class l09 implements wa4, gkc {
    public final /* synthetic */ mna a;

    public /* synthetic */ l09(mna mnaVar) {
        this.a = mnaVar;
    }

    @Override // gkc
    public final Object f(Integer num, Object obj) {
        mna mnaVar = this.a;
        mnaVar.j();
        if (num.intValue() != -1) {
            return Boolean.FALSE;
        }
        mnaVar.i(new k09(mnaVar, (byte) 1), null);
        return Boolean.TRUE;
    }

    @Override // wa4
    public final void q(int i, float f, float f2, xa4 xa4Var) {
        this.a.o();
    }

    @Override // wa4
    public final void J(float f, int i) {
    }
}
