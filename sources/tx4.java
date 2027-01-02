// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class tx4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cy4 b;

    public /* synthetic */ tx4(cy4 cy4Var, byte b) {
        this.a = b;
        this.b = cy4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        cy4 cy4Var = this.b;
        switch (b) {
            case 0:
                cy4Var.n.setVisibility(8);
                break;
            case 1:
                if (!cy4Var.B) {
                    cy4Var.o.setVisibility(8);
                    break;
                }
                break;
            case 2:
                cy4Var.b.presentFragment(new oxa());
                break;
            case 3:
                cy4Var.b.presentFragment(new epe());
                break;
            case 4:
                if (!cy4Var.A) {
                    cy4Var.i.setVisibility(8);
                }
                ((zd9) cy4Var.f.b).C0();
                break;
            default:
                cy4Var.f();
                break;
        }
    }
}
