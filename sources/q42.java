// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q42 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x42 b;
    public final /* synthetic */ wk5 c;

    public /* synthetic */ q42(x42 x42Var, wk5 wk5Var, byte b) {
        this.a = b;
        this.b = x42Var;
        this.c = wk5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wk5 wk5Var = this.c;
        x42 x42Var = this.b;
        switch (b) {
            case 0:
                try {
                    ((jm2) wk5Var).y();
                } catch (Exception unused) {
                }
                gl.d3(new q42(x42Var, wk5Var, (byte) 1));
                break;
            default:
                x42Var.T(wk5Var);
                break;
        }
    }
}
