// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jx8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mx8 b;
    public final /* synthetic */ int c;

    public /* synthetic */ jx8(mx8 mx8Var, int i, byte b) {
        this.a = b;
        this.b = mx8Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        mx8 mx8Var = this.b;
        switch (b) {
            case 0:
                mx8Var.b.e(i, mx8Var.d.i(i));
                break;
            default:
                mx8Var.b.e(i, mx8Var.d.i(i));
                break;
        }
    }
}
