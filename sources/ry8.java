// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ry8 implements sa4, jic {
    public final /* synthetic */ qla a;

    public /* synthetic */ ry8(qla qlaVar) {
        this.a = qlaVar;
    }

    @Override // sa4
    public final void D(int i, float f, float f2, ta4 ta4Var) {
        this.a.l();
    }

    @Override // jic
    public final Object g(Integer num, Object obj) {
        qla qlaVar = this.a;
        qlaVar.i();
        if (num.intValue() != -1) {
            return Boolean.FALSE;
        }
        qlaVar.h(new sy8(qlaVar, (byte) 1), null);
        return Boolean.TRUE;
    }

    @Override // sa4
    public final void G(float f, int i) {
    }
}
