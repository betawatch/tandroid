// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a09 implements sa4, zjc {
    public final /* synthetic */ ana a;

    public /* synthetic */ a09(ana anaVar) {
        this.a = anaVar;
    }

    @Override // sa4
    public final void A(int i, float f, float f2, ta4 ta4Var) {
        this.a.n();
    }

    @Override // zjc
    public final Object g(Integer num, Object obj) {
        ana anaVar = this.a;
        anaVar.j();
        if (num.intValue() != -1) {
            return Boolean.FALSE;
        }
        anaVar.i(new b09(anaVar, (byte) 1), null);
        return Boolean.TRUE;
    }

    @Override // sa4
    public final void J(float f, int i) {
    }
}
