// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g12 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w22 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ g12(w22 w22Var, boolean z, byte b) {
        this.a = b;
        this.b = w22Var;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        w22 w22Var = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    w22Var.C0.setVisibility(8);
                    break;
                }
                break;
            case 1:
                if (!z) {
                    w22Var.E0.setVisibility(8);
                    break;
                }
                break;
            default:
                if (!z) {
                    w22Var.getClass();
                    break;
                } else {
                    w22Var.B2.setVisibility(4);
                    break;
                }
        }
    }
}
