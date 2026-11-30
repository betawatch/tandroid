// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class o72 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ju3 b;

    public /* synthetic */ o72(ju3 ju3Var, byte b) {
        this.a = b;
        this.b = ju3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ju3 ju3Var = this.b;
        switch (b) {
            case 0:
                iu3 iu3Var = ju3Var.d;
                iu3Var.requestFocus();
                gl.F3(iu3Var);
                break;
            default:
                gl.u1(ju3Var.d);
                break;
        }
    }
}
