// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class td9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wd9 b;

    public /* synthetic */ td9(wd9 wd9Var, byte b) {
        this.a = b;
        this.b = wd9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wd9 wd9Var = this.b;
        switch (b) {
            case 0:
                int i = wd9Var.a;
                xd9 xd9Var = wd9Var.w;
                if (i != 0) {
                    xd9Var.onBackPressed();
                    break;
                } else {
                    xd9Var.dismiss();
                    break;
                }
            default:
                gl.F3(wd9Var.n.d);
                break;
        }
    }
}
