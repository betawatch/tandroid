// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class s39 implements lc4, obf {
    public final /* synthetic */ eqa a;

    public /* synthetic */ s39(eqa eqaVar) {
        this.a = eqaVar;
    }

    @Override // lc4
    public final void G(int i, float f, float f2, mc4 mc4Var) {
        this.a.o();
    }

    @Override // obf
    public final Object h(Integer num, Object obj) {
        eqa eqaVar = this.a;
        eqaVar.j();
        if (num.intValue() != -1) {
            return Boolean.FALSE;
        }
        eqaVar.i(new r39(eqaVar, (byte) 1), null);
        return Boolean.TRUE;
    }

    @Override // lc4
    public final void V(float f, int i) {
    }
}
