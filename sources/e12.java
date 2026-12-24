// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e12 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u22 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ e12(u22 u22Var, boolean z, byte b) {
        this.a = b;
        this.b = u22Var;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        u22 u22Var = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    u22Var.C0.setVisibility(8);
                    break;
                }
                break;
            case 1:
                if (!z) {
                    u22Var.E0.setVisibility(8);
                    break;
                }
                break;
            default:
                if (!z) {
                    u22Var.getClass();
                    break;
                } else {
                    u22Var.B2.setVisibility(4);
                    break;
                }
        }
    }
}
