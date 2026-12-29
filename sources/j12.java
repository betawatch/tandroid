// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class j12 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w22 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ j12(w22 w22Var, boolean z, byte b) {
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
                    w22Var.F0.setVisibility(8);
                    break;
                }
                break;
            case 1:
                if (!z) {
                    w22Var.H0.setVisibility(8);
                    break;
                }
                break;
            default:
                if (!z) {
                    w22Var.getClass();
                    break;
                } else {
                    w22Var.E2.setVisibility(4);
                    break;
                }
        }
    }
}
