// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qe1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ re1 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ qe1(re1 re1Var, boolean z, byte b) {
        this.a = b;
        this.b = re1Var;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        re1 re1Var = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    re1Var.Y0.setVisibility(8);
                    break;
                }
                break;
            default:
                if (!z) {
                    re1Var.c1.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
