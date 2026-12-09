// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i05 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q05 b;

    public /* synthetic */ i05(q05 q05Var, byte b) {
        this.a = b;
        this.b = q05Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        q05 q05Var = this.b;
        switch (b) {
            case 0:
                if (!q05Var.B) {
                    q05Var.o.setVisibility(8);
                    break;
                }
                break;
            case 1:
                q05Var.b.presentFragment(new y7b());
                break;
            case 2:
                q05Var.b.presentFragment(new gqb());
                break;
            case 3:
                if (!q05Var.A) {
                    q05Var.i.setVisibility(8);
                }
                q05Var.f.a.u0();
                break;
            case 4:
                q05Var.n.setVisibility(8);
                break;
            default:
                q05Var.f();
                break;
        }
    }
}
