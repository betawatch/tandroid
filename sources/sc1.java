// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class sc1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tc1 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ sc1(tc1 tc1Var, boolean z, byte b) {
        this.a = b;
        this.b = tc1Var;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        tc1 tc1Var = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    tc1Var.V0.setVisibility(8);
                    break;
                }
                break;
            default:
                if (!z) {
                    tc1Var.Z0.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
