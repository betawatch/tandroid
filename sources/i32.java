// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class i32 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y42 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ i32(y42 y42Var, boolean z, byte b) {
        this.a = b;
        this.b = y42Var;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        y42 y42Var = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    y42Var.F0.setVisibility(8);
                    break;
                }
                break;
            case 1:
                if (!z) {
                    y42Var.H0.setVisibility(8);
                    break;
                }
                break;
            default:
                if (!z) {
                    y42Var.getClass();
                    break;
                } else {
                    y42Var.E2.setVisibility(4);
                    break;
                }
        }
    }
}
