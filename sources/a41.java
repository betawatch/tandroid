// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a41 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h41 b;

    public /* synthetic */ a41(h41 h41Var, byte b) {
        this.a = b;
        this.b = h41Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        h41 h41Var = this.b;
        switch (b) {
            case 0:
                h41Var.h0();
                break;
            case 1:
                h41Var.l0();
                break;
            default:
                a41 a41Var = h41Var.e;
                gl.r(a41Var);
                gl.e3(a41Var, 5000L);
                break;
        }
    }
}
