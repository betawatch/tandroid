// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e65 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n65 b;

    public /* synthetic */ e65(n65 n65Var, byte b) {
        this.a = b;
        this.b = n65Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        n65 n65Var = this.b;
        switch (b) {
            case 0:
                n65Var.n.setVisibility(8);
                break;
            case 1:
                if (!n65Var.B) {
                    n65Var.o.setVisibility(8);
                    break;
                }
                break;
            case 2:
                n65Var.b.presentFragment(new wib());
                break;
            case 3:
                n65Var.b.presentFragment(new ild());
                break;
            case 4:
                if (!n65Var.A) {
                    n65Var.i.setVisibility(8);
                }
                n65Var.f.a.F0();
                break;
            default:
                n65Var.f();
                break;
        }
    }
}
