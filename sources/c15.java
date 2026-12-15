// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c15 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l15 b;

    public /* synthetic */ c15(l15 l15Var, byte b) {
        this.a = b;
        this.b = l15Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        l15 l15Var = this.b;
        switch (b) {
            case 0:
                l15Var.n.setVisibility(8);
                break;
            case 1:
                if (!l15Var.B) {
                    l15Var.o.setVisibility(8);
                    break;
                }
                break;
            case 2:
                l15Var.b.presentFragment(new m9b());
                break;
            case 3:
                l15Var.b.presentFragment(new bsb());
                break;
            case 4:
                if (!l15Var.A) {
                    l15Var.i.setVisibility(8);
                }
                l15Var.f.a.z0();
                break;
            default:
                l15Var.f();
                break;
        }
    }
}
