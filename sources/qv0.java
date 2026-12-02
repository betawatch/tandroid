// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qv0 implements vhc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fv3 b;

    public /* synthetic */ qv0(fv3 fv3Var, byte b) {
        this.a = b;
        this.b = fv3Var;
    }

    @Override // vhc
    public final void a(Object obj) {
        byte b = this.a;
        fv3 fv3Var = this.b;
        switch (b) {
            case 0:
                gl.u1(fv3Var);
                gl.e3((Runnable) obj, 80L);
                break;
            default:
                fv3Var.H(((Integer) obj).intValue());
                break;
        }
    }
}
