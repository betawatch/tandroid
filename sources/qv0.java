// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qv0 implements shc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gv3 b;

    public /* synthetic */ qv0(gv3 gv3Var, byte b) {
        this.a = b;
        this.b = gv3Var;
    }

    @Override // shc
    public final void a(Object obj) {
        byte b = this.a;
        gv3 gv3Var = this.b;
        switch (b) {
            case 0:
                gl.u1(gv3Var);
                gl.e3((Runnable) obj, 80L);
                break;
            default:
                gv3Var.H(((Integer) obj).intValue());
                break;
        }
    }
}
