// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t02 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j22 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ t02(j22 j22Var, boolean z, byte b) {
        this.a = b;
        this.b = j22Var;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        j22 j22Var = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    j22Var.C0.setVisibility(8);
                    break;
                }
                break;
            case 1:
                if (!z) {
                    j22Var.E0.setVisibility(8);
                    break;
                }
                break;
            default:
                if (!z) {
                    j22Var.getClass();
                    break;
                } else {
                    j22Var.B2.setVisibility(4);
                    break;
                }
        }
    }
}
