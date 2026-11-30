// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qh6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yh6 b;
    public final /* synthetic */ int c;

    public /* synthetic */ qh6(yh6 yh6Var, int i, byte b) {
        this.a = b;
        this.b = yh6Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        yh6 yh6Var = this.b;
        switch (b) {
            case 0:
                gl.d3(new qh6(yh6Var, i, (byte) 1));
                break;
            case 1:
                yh6Var.z(i);
                break;
            default:
                yh6Var.f.f[i].D(1.0f);
                break;
        }
    }
}
