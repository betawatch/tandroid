// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lib implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rib b;

    public /* synthetic */ lib(rib ribVar, byte b) {
        this.a = b;
        this.b = ribVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rib ribVar = this.b;
        switch (b) {
            case 0:
                ribVar.b();
                break;
            case 1:
                bm.f3(new lib(ribVar, (byte) 0));
                break;
            case 2:
                ribVar.dismiss();
                break;
            default:
                kp9 kp9Var = ribVar.I;
                if (kp9Var != null) {
                    kp9Var.a(null);
                    ribVar.I = null;
                }
                ribVar.dismiss();
                break;
        }
    }
}
