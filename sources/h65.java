// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class h65 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q65 b;

    public /* synthetic */ h65(q65 q65Var, byte b) {
        this.a = b;
        this.b = q65Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        q65 q65Var = this.b;
        switch (b) {
            case 0:
                q65Var.n.setVisibility(8);
                break;
            case 1:
                if (!q65Var.B) {
                    q65Var.o.setVisibility(8);
                    break;
                }
                break;
            case 2:
                q65Var.b.presentFragment(new eib());
                break;
            case 3:
                q65Var.b.presentFragment(new x0c());
                break;
            case 4:
                if (!q65Var.A) {
                    q65Var.i.setVisibility(8);
                }
                q65Var.f.a.H0();
                break;
            default:
                q65Var.f();
                break;
        }
    }
}
