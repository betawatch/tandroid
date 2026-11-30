// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uab implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ abb b;

    public /* synthetic */ uab(abb abbVar, byte b) {
        this.a = b;
        this.b = abbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        abb abbVar = this.b;
        switch (b) {
            case 0:
                abbVar.b();
                break;
            case 1:
                gl.d3(new uab(abbVar, (byte) 0));
                break;
            case 2:
                abbVar.dismiss();
                break;
            default:
                ak9 ak9Var = abbVar.I;
                if (ak9Var != null) {
                    ak9Var.a(null);
                    abbVar.I = null;
                }
                abbVar.dismiss();
                break;
        }
    }
}
