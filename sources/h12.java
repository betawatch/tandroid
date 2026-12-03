// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h12 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x22 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ h12(x22 x22Var, boolean z, byte b) {
        this.a = b;
        this.b = x22Var;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        x22 x22Var = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    x22Var.C0.setVisibility(8);
                    break;
                }
                break;
            case 1:
                if (!z) {
                    x22Var.E0.setVisibility(8);
                    break;
                }
                break;
            default:
                if (!z) {
                    x22Var.getClass();
                    break;
                } else {
                    x22Var.B2.setVisibility(4);
                    break;
                }
        }
    }
}
