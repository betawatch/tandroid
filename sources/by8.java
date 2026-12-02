// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class by8 implements y94, phc {
    public final /* synthetic */ cla a;

    public /* synthetic */ by8(cla claVar) {
        this.a = claVar;
    }

    @Override // phc
    public final Object g(Integer num, Object obj) {
        cla claVar = this.a;
        claVar.i();
        if (num.intValue() != -1) {
            return Boolean.FALSE;
        }
        claVar.h(new cy8(claVar, (byte) 1), null);
        return Boolean.TRUE;
    }

    @Override // y94
    public final void v(int i, float f, float f2, z94 z94Var) {
        this.a.l();
    }

    @Override // y94
    public final void D(float f, int i) {
    }
}
