// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tc1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uc1 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ tc1(uc1 uc1Var, boolean z, byte b) {
        this.a = b;
        this.b = uc1Var;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        uc1 uc1Var = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    uc1Var.V0.setVisibility(8);
                    break;
                }
                break;
            default:
                if (!z) {
                    uc1Var.Z0.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
