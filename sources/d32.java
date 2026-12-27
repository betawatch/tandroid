// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d32 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t42 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ d32(t42 t42Var, boolean z, byte b) {
        this.a = b;
        this.b = t42Var;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        t42 t42Var = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    t42Var.F0.setVisibility(8);
                    break;
                }
                break;
            case 1:
                if (!z) {
                    t42Var.H0.setVisibility(8);
                    break;
                }
                break;
            default:
                if (!z) {
                    t42Var.getClass();
                    break;
                } else {
                    t42Var.E2.setVisibility(4);
                    break;
                }
        }
    }
}
