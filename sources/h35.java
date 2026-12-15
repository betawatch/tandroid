// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h35 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j35 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ h35(j35 j35Var, boolean z, byte b) {
        this.a = b;
        this.b = j35Var;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        j35 j35Var = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    j35Var.H.setVisibility(8);
                    break;
                }
                break;
            default:
                if (!z) {
                    j35Var.w.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
