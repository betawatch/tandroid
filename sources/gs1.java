// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class gs1 extends kz6 {
    public final /* synthetic */ ov1 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gs1(ov1 ov1Var, jr1 jr1Var, mr1 mr1Var) {
        super(jr1Var, mr1Var);
        this.x = ov1Var;
    }

    @Override // kz6
    public final void p(int i) {
        if (this.x.pb) {
            if (i == 0) {
                i = 1;
            } else if (i == 1) {
                i = 0;
            }
        }
        this.b = i;
    }
}
