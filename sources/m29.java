// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m29 implements nb4, kmc {
    public final /* synthetic */ ipa a;

    public /* synthetic */ m29(ipa ipaVar) {
        this.a = ipaVar;
    }

    @Override // kmc
    public final Object f(Integer num, Object obj) {
        ipa ipaVar = this.a;
        ipaVar.j();
        if (num.intValue() != -1) {
            return Boolean.FALSE;
        }
        ipaVar.i(new l29(ipaVar, (byte) 1), null);
        return Boolean.TRUE;
    }

    @Override // nb4
    public final void w(int i, float f, float f2, ob4 ob4Var) {
        this.a.o();
    }

    @Override // nb4
    public final void F(float f, int i) {
    }
}
