// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ov8 implements b94, afc {
    public final /* synthetic */ pia a;

    public /* synthetic */ ov8(pia piaVar) {
        this.a = piaVar;
    }

    @Override // afc
    public final Object h(Integer num, Object obj) {
        pia piaVar = this.a;
        piaVar.i();
        if (num.intValue() != -1) {
            return Boolean.FALSE;
        }
        piaVar.h(new pv8(piaVar, (byte) 1), null);
        return Boolean.TRUE;
    }

    @Override // b94
    public final void t(int i, float f, float f2, c94 c94Var) {
        this.a.l();
    }

    @Override // b94
    public final void v0(float f, int i) {
    }
}
