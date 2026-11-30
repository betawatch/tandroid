// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fm1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ww9 b;

    public /* synthetic */ fm1(ww9 ww9Var, byte b) {
        this.a = b;
        this.b = ww9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ww9 ww9Var = this.b;
        switch (b) {
            case 0:
                if (!ww9Var.N) {
                    ww9Var.N = true;
                    ww9Var.a(new fm1(ww9Var, (byte) 2), false);
                    ww9Var.s.invalidate();
                    break;
                }
                break;
            case 1:
                ww9Var.dismiss();
                break;
            case 2:
                ww9Var.getClass();
                gl.d3(new fm1(ww9Var, (byte) 4));
                break;
            case 3:
                gl.d3(new fm1(ww9Var, (byte) 5));
                break;
            case 4:
                ww9Var.c();
                break;
            default:
                ww9Var.b();
                break;
        }
    }
}
