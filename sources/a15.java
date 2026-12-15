// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a15 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j15 b;

    public /* synthetic */ a15(j15 j15Var, byte b) {
        this.a = b;
        this.b = j15Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        j15 j15Var = this.b;
        switch (b) {
            case 0:
                j15Var.n.setVisibility(8);
                break;
            case 1:
                if (!j15Var.B) {
                    j15Var.o.setVisibility(8);
                    break;
                }
                break;
            case 2:
                j15Var.b.presentFragment(new k9b());
                break;
            case 3:
                j15Var.b.presentFragment(new yrb());
                break;
            case 4:
                if (!j15Var.A) {
                    j15Var.i.setVisibility(8);
                }
                j15Var.f.a.z0();
                break;
            default:
                j15Var.f();
                break;
        }
    }
}
