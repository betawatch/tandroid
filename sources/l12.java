// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l12 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b32 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ l12(b32 b32Var, boolean z, byte b) {
        this.a = b;
        this.b = b32Var;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        b32 b32Var = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    b32Var.C0.setVisibility(8);
                    break;
                }
                break;
            case 1:
                if (!z) {
                    b32Var.E0.setVisibility(8);
                    break;
                }
                break;
            default:
                if (!z) {
                    b32Var.getClass();
                    break;
                } else {
                    b32Var.B2.setVisibility(4);
                    break;
                }
        }
    }
}
